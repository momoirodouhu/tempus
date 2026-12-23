package com.eddyizm.tempus.github.utils;

import com.eddyizm.tempus.BuildConfig;
import com.eddyizm.tempus.github.models.LatestRelease;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UpdateUtil {
    private static final Pattern BASE_VERSION_PATTERN = Pattern.compile("^[^0-9]*([0-9]+(?:\\.[0-9]+)*)");
    private static final Pattern MOMOIRO_SUFFIX_PATTERN = Pattern.compile("(?i)momoiro(\\d+)$");

    public static boolean showUpdateDialog(LatestRelease release) {
        if (release == null || release.getTagName() == null) return false;
        String localVersion = (BuildConfig.RELEASE_TAG != null && !BuildConfig.RELEASE_TAG.isEmpty())
                ? BuildConfig.RELEASE_TAG
                : BuildConfig.VERSION_NAME;
        return isRemoteNewer(localVersion, release.getTagName());
    }

    public static boolean isRemoteNewer(String localVersion, String remoteTag) {
        if (localVersion == null || localVersion.isEmpty() || remoteTag == null || remoteTag.isEmpty()) {
            return false;
        }

        Matcher localBaseMatcher = BASE_VERSION_PATTERN.matcher(localVersion);
        Matcher remoteBaseMatcher = BASE_VERSION_PATTERN.matcher(remoteTag);
        if (!localBaseMatcher.find() || !remoteBaseMatcher.find()) {
            return false;
        }

        try {
            String[] localParts = localBaseMatcher.group(1).split("\\.");
            String[] remoteParts = remoteBaseMatcher.group(1).split("\\.");
            int maxLen = Math.max(localParts.length, remoteParts.length);

            for (int i = 0; i < maxLen; i++) {
                int localPart = i < localParts.length ? Integer.parseInt(localParts[i]) : 0;
                int remotePart = i < remoteParts.length ? Integer.parseInt(remoteParts[i]) : 0;

                if (localPart != remotePart) {
                    return localPart < remotePart;
                }
            }

            Matcher localSuffixMatcher = MOMOIRO_SUFFIX_PATTERN.matcher(localVersion);
            Matcher remoteSuffixMatcher = MOMOIRO_SUFFIX_PATTERN.matcher(remoteTag);
            if (localSuffixMatcher.find() && remoteSuffixMatcher.find()) {
                int localNum = Integer.parseInt(localSuffixMatcher.group(1));
                int remoteNum = Integer.parseInt(remoteSuffixMatcher.group(1));
                return localNum < remoteNum;
            }
        } catch (Exception exception) {
            return false;
        }

        return false;
    }
}
