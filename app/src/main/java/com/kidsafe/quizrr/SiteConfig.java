package com.kidsafe.quizrr;

import android.net.Uri;

/** The only settings you should need to change. */
final class SiteConfig {

    /** The page the app opens on. */
    static final String HOME_URL = "https://app.quizrr.in/";

    /**
     * Websites allowed to open as full pages. Everything under these hosts is allowed
     * (any path). Anything else is blocked.
     *
     * If logging in or paying sends the child to another site that gets blocked,
     * add that exact host here, e.g. "auth.quizrr.in".
     */
    static final String[] ALLOWED_HOSTS = {
            "app.quizrr.in",
    };

    /** Let the site save files (e.g. PDFs) to the Downloads folder. */
    static final boolean ALLOW_DOWNLOADS = true;

    static boolean isAllowed(Uri uri) {
        if (uri == null || !"https".equalsIgnoreCase(uri.getScheme())) return false;
        String host = uri.getHost();
        if (host == null) return false;
        for (String allowed : ALLOWED_HOSTS) {
            if (host.equalsIgnoreCase(allowed)) return true;
        }
        return false;
    }

    private SiteConfig() {}
}
