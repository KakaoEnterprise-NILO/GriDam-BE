package nilo.gridam.global.auth.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.avatar.converter.AvatarConverter;
import nilo.gridam.domain.avatar.dto.AvatarRequestDto;
import nilo.gridam.domain.avatar.dto.AvatarResponseDto;
import nilo.gridam.domain.avatar.entity.Avatar;
import nilo.gridam.domain.avatar.repository.AvatarRepository;
import nilo.gridam.domain.avatar.service.AvatarService;
import nilo.gridam.domain.enums.EntityType;
import nilo.gridam.domain.image.converter.ImageConverter;
import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.image.repository.ImageRepository;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.converter.ChildConverter;
import nilo.gridam.domain.user.converter.FamilyConverter;
import nilo.gridam.domain.user.converter.UserConverter;
import nilo.gridam.domain.user.dto.ChildRequestDto;
import nilo.gridam.domain.user.dto.ChildResponseDto;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.Child;
import nilo.gridam.domain.user.entity.Family;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.ChildRepository;
import nilo.gridam.domain.user.repository.FamilyRepository;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.auth.code.AuthErrorStatus;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;
import nilo.gridam.global.auth.util.JwtTokenProvider;
import nilo.gridam.global.auth.util.RedisUtil;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final UserRepository userRepository;
    private final FamilyRepository familyRepository;
    private final ChildRepository childRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final RedisUtil redisUtil;
    private final AvatarService avatarService;
    private final AvatarRepository avatarRepository;
    private final ImageRepository imageRepository;

    @Override
    public UserResponseDto.SignUp parentSignUp(UserRequestDto.ParentSignUp request) {
        if (userRepository.existsByUserID(request.getUserID())) {
            throw new RestApiException(UserErrorStatus.ALREADY_EXIST_USER);
        }

        Family family;
        if(request.getFamilyCode() == null || request.getFamilyCode().isBlank()) {
            family = FamilyConverter.toFamily();
            familyRepository.save(family);
        } else {
            family = familyRepository.findByCode(request.getFamilyCode())
                    .orElseThrow(() -> new RestApiException(UserErrorStatus.INVALID_FAMILY_CODE));
        }

        User user = UserConverter.toUser(request, family, passwordEncoder);
        return UserConverter.toSignUpDto(userRepository.save(user));
    }

    @Override
    public ChildResponseDto.SignUp childSignUp(ChildRequestDto.ChildSignUp request) {

        Family family = familyRepository.findByCode(request.getFamilyCode())
                .orElseThrow(() -> new RestApiException(UserErrorStatus.INVALID_FAMILY_CODE));

        Child child = ChildConverter.toChild(request, family);
        childRepository.save(child);

        AvatarRequestDto.GenerateAvatar avatarRequest = AvatarConverter.toAvatarRequest(request);
        AvatarResponseDto.GenerateAvatar avatarResponse = avatarService.generateAvatar(avatarRequest);

        Avatar avatar = AvatarConverter.toAvatar(child, avatarResponse.getAvatarName());

        Image image = ImageConverter.toImage(avatarResponse.getImageUrl(), EntityType.AVATAR, null);
        imageRepository.save(image);

        avatar.setImage(image);
        avatarRepository.save(avatar);

        image.setEntityId(avatar.getId().toString());
        imageRepository.save(image);

        return ChildConverter.toChildSignUpDto(child, avatar);
    }

    @Override
    public JwtToken login(UserRequestDto.Login request) {
        
        // 1. Login ID/PW 를 기반으로 AuthenticationToken 생성
        UsernamePasswordAuthenticationToken authenticationToken = UserConverter.toAuthentication(request);

        // 2. 실제로 검증 (사용자 비밀번호 체크) 이 이루어지는 부분
        //    authenticate 메서드가 실행이 될 때 CustomUserDetailsService 에서 만들었던 loadUserByUsername 메서드가 실행됨
        Authentication authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);

        // 3. 인증 정보를 기반으로 JWT 토큰 생성
        JwtToken jwtToken = jwtTokenProvider.generateToken(authentication);

        // 4. RefreshToken 저장 (redis)
        redisUtil.save(request.getUserID(), jwtToken.getRefreshToken());

        // 5. 토큰 발급
        return jwtToken;
    }

    @Override
    public JwtToken reissue(TokenRequestDto request) {
        // 1. Access Token에서 User ID 추출
        Authentication authentication = jwtTokenProvider.getAuthentication(request.getAccessToken());
        String userID = authentication.getName();

        // 2. Redis에서 User ID 기반으로 저장된 Refresh Token 조회
        String storedRefreshToken = redisUtil.findByKey(userID);
        if (storedRefreshToken == null) {
            throw new RestApiException(UserErrorStatus.ALREADY_LOGOUT);
        }

        // 3. 요청된 Refresh Token과 Redis에 저장된 값 비교
        if (!storedRefreshToken.equals(request.getRefreshToken())) {
            throw new RestApiException(AuthErrorStatus.INVALID_TOKEN_INFO);
        }

        // 4. 새로운 토큰 생성 (Access & Refresh)
        return jwtTokenProvider.reissueAccessToken(request.getRefreshToken());
    }

    @Override
    public String logout(UserRequestDto.Logout request){
        if (!jwtTokenProvider.validateToken(request.getAccessToken())){
            throw new RestApiException(AuthErrorStatus.INVALID_TOKEN);
        }

        Authentication authentication = jwtTokenProvider.getAuthentication(request.getAccessToken());

        redisUtil.delete(authentication.getName());

        Long expiration = jwtTokenProvider.getExpiration(request.getAccessToken());
        redisUtil.logout(request.getAccessToken(), expiration);

        return "성공적으로 로그아웃 되었습니다.";
    }
}
