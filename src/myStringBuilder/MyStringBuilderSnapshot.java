package myStringBuilder;

import java.time.LocalDateTime;

public record MyStringBuilderSnapshot(
        String text,
        LocalDateTime timestamp
) {
    public static MyStringBuilderSnapshot of(String text) {
        return new MyStringBuilderSnapshot(text, LocalDateTime.now());
    }
}
