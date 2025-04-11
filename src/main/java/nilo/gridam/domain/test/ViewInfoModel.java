package nilo.gridam.domain.test;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ViewInfoModel {
    private String callId;    // Redis에 저장할 키 값
    private String openedAt;  // Redis에 저장할 값
}
