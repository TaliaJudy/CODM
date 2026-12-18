# CYTRA CODM

A small standalone Android gaming companion. It is not a modified Ninja CODM APK.

## Features
- No account, license key, subscription, or expiry.
- Opens an installed CODM Global or Garena app.
- Stores loadout and sensitivity notes locally on the phone.
- Does not modify CODM files or gameplay.

## Build from GitHub on a phone
1. Upload the contents of this ZIP to the root of your GitHub repository.
2. Ensure `.github/workflows/android.yml` and the `app/` folder are present.
3. Open the repository Actions tab.
4. Select **Build CYTRA CODM APK** and tap **Run workflow**.
5. Open the successful run and download the **CYTRA-CODM-APK** artifact ZIP.
6. Extract it and install `app-debug.apk`.

The workflow builds a debug APK for Android 6.0 and newer.
