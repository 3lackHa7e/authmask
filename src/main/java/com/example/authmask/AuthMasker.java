package com.example.authmask;

import net.minecraft.util.FormattedCharSequence;

import java.util.Locale;
import java.util.Set;

public final class AuthMasker {
    // Add or remove commands here (lowercase, without the leading '/').
    public static final Set<String> AUTH_COMMANDS = Set.of(
        "login", "l", "log",
        "register", "reg",
        "changepassword", "changepass", "cp",
        "unregister", "unreg",
        "pass", "password", "auth"
    );

    private AuthMasker() {}

    public static int getMaskStartIndex(String input) {
        if (input == null || !input.startsWith("/")) {
            return -1;
        }

        int firstSpace = input.indexOf(' ');
        if (firstSpace == -1) {
            return -1;
        }

        String rawCommand = input.substring(1, firstSpace).toLowerCase(Locale.ROOT);
        int colonIndex = rawCommand.indexOf(':');
        String command = (colonIndex >= 0) ? rawCommand.substring(colonIndex + 1) : rawCommand;

        if (AUTH_COMMANDS.contains(command)) {
            return firstSpace + 1;
        }
        return -1;
    }

    public static boolean isAuthCommand(String input) {
        return getMaskStartIndex(input) != -1;
    }

    public static FormattedCharSequence maskSequence(
        String fullInput,
        int displayPos,
        FormattedCharSequence original
    ) {
        int maskStart = getMaskStartIndex(fullInput);
        if (maskStart == -1) {
            return original;
        }

        return sink -> {
            int[] utf16Offset = {0};
            return original.accept((index, style, codePoint) -> {
                int globalIndex = displayPos + utf16Offset[0];
                utf16Offset[0] += Character.charCount(codePoint);

                // Replace '*' with '•' if you prefer bullet dots
                int outputChar = (globalIndex >= maskStart && codePoint != ' ') ? '*' : codePoint;
                return sink.accept(index, style, outputChar);
            });
        };
    }
}