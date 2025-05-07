package nilo.gridam.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.domain.image.code.ImageErrorStatus;
import nilo.gridam.global.exception.RestApiException;

@Getter
@AllArgsConstructor
public enum Keyword {

    // HAPPY
    JOY("HAPPY"),
    CONNECTION("HAPPY"),
    POSITIVITY("HAPPY"),
    FRIENDSHIP("HAPPY"),
    WARMTH("HAPPY"),
    FREEDOM("HAPPY"),
    COMFORT("HAPPY"),
    GRATITUDE("HAPPY"),

    // SAD
    LOSS("SAD"),
    EMPTINESS("SAD"),
    ISOLATION("SAD"),
    NOSTALGIA("SAD"),
    GRIEF("SAD"),
    REGRET("SAD"),
    LONGING("SAD"),
    QUIETNESS("SAD"),

    // JOY
    ENERGY("JOY"),
    EXCITEMENT("JOY"),
    CELEBRATION("JOY"),
    VITALITY("JOY"),
    SATISFACTION("JOY"),
    OPENNESS("JOY"),
    RADIANCE("JOY"),
    UPLIFT("JOY"),

    // ANGRY
    CONFLICT("ANGRY"),
    TENSION("ANGRY"),
    FRUSTRATION("ANGRY"),
    RESENTMENT("ANGRY"),
    AGGRESSION("ANGRY"),
    EXPLOSION("ANGRY"),
    CHAOS("ANGRY"),
    INTENSITY("ANGRY"),

    // FEAR
    ANXIETY("FEAR"),
    UNCERTAINTY("FEAR"),
    DANGER("FEAR"),
    PARANOIA("FEAR"),
    HELPLESSNESS("FEAR"),
    VULNERABILITY("FEAR"),
    THREAT("FEAR"),
    HESITATION("FEAR"),

    // SURPRISE
    UNEXPECTED("SURPRISE"),
    DISCOVERY("SURPRISE"),
    CHANGE("SURPRISE"),
    SPONTANEITY("SURPRISE"),
    WONDER("SURPRISE"),
    SHOCK("SURPRISE"),
    REALIZATION("SURPRISE"),
    NEWNESS("SURPRISE"),

    // DISGUST
    REJECTION("DISGUST"),
    DISCOMFORT("DISGUST"),
    REPULSION("DISGUST"),
    AVERSION("DISGUST"),
    NAUSEA("DISGUST"),
    CONTAMINATION("DISGUST"),
    DISTASTE("DISGUST"),
    DISAPPROVAL("DISGUST"),

    // ANXIOUS
    ANTICIPATION("ANXIOUS"),
    WORRY("ANXIOUS"),
    OVERTHINKING("ANXIOUS"),
    NERVOUSNESS("ANXIOUS"),
    RESTLESSNESS("ANXIOUS"),
    DELAY("ANXIOUS"),
    CONCERN("ANXIOUS"),

    // NONE
    NEUTRALITY("NONE"),
    SIMPLICITY("NONE"),
    ROUTINE("NONE"),
    DAILY_LIFE("NONE"),
    ENVIRONMENT("NONE"),
    PATTERN("NONE"),
    SPACE("NONE"),
    SILENCE("NONE");

    private final String emotion;

    public static Keyword of(String value) {
        try {
            return Keyword.valueOf(value.toUpperCase().replace(" ", "_"));
        } catch (Exception e) {
            throw new RestApiException(ImageErrorStatus.INVALID_KEYWORD);
        }
    }
}
