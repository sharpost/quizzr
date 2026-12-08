# Quizrr Kids App

An Android app that opens **https://app.quizrr.in** and nothing else. It's for
children who should study on Quizrr without access to a full web browser.

## What it does

| Situation | Result |
|---|---|
| Any page on `app.quizrr.in` | Opens normally (logins are remembered) |
| A link to any other website | Blocked with "This link is not allowed in this app" |
| Links that open other apps (`intent://`, Play Store, WhatsApp, phone, email…) | Blocked |
| Links that would open a new tab/window | Open inside the app, and go through the same check |
| Long-press text → "Web search", "Share", "Translate", "Open" | Removed (only Cut/Copy/Paste/Select all are left) |
| Back button on the first page | Does nothing (the app stays open) |
| No internet | Shows a "Try again" page |
| Videos | Can play full screen inside the app |
| File upload / downloads | Work (downloads go to the Downloads folder; set `ALLOW_DOWNLOADS = false` to turn them off) |

Videos, payment widgets and other content *embedded* in a Quizrr page still load,
because they are part of the page. The child can't navigate away to those sites.

## Changing the allowed sites

Edit `app/src/main/java/com/kidsafe/quizrr/SiteConfig.java`:

```java
static final String[] ALLOWED_HOSTS = {
        "app.quizrr.in",
};
```

If logging in (or paying) moves to a different address and you see the
"not allowed" message, add that host to the list (for example `"auth.quizrr.in"`)
and rebuild.

> **Note on "Sign in with Google":** Google blocks its sign-in page inside apps like
> this one. Use Quizrr's phone/email login in this app.

## Getting the APK

**Option A: GitHub (no software to install)**
1. Create a new GitHub repository and upload this folder to it.
2. Open the **Actions** tab. The *Build APK* workflow runs on every push (you can
   also start it by hand with *Run workflow*).
3. When it finishes, download **quizrr-kids-apk** from the run's *Artifacts*,
   unzip it, and copy `app-release.apk` to the phone.

**Option B: Android Studio**
Open this folder in Android Studio, then choose *Build → Build App Bundle(s) / APK(s) → Build APK(s)*.

Install on the phone: open the APK and allow "Install unknown apps" for the file
manager when asked.

## Locking the phone to this app (important)

On its own, the app can't stop a child from leaving it and opening Chrome.
Android's parental tools do that. Use one or both:

1. **Google Family Link** (recommended for a child's phone)
   - In Family Link → your child → *Controls → App limits*, set **Chrome** (and
     any other browser) to **Blocked**, and leave this app **Always allowed**.
   - In *Controls → Google Play*, require approval for new apps, so the child
     can't install another browser.
2. **App pinning** (locks the screen to one app; no install needed)
   - *Settings → Security (or Security & privacy) → More security settings → App pinning* → turn on,
     and turn on **Ask for PIN before unpinning**.
   - Open this app, go to the Recents/Overview screen, tap the app's icon at the top → **Pin**.
   - The child can't leave the app until the PIN is entered.

Also consider disabling Chrome outright: *Settings → Apps → Chrome → Disable*.
