# MAT MAJHA AI CINEMATIC STUDIO — Android Foundation

ही **Native Android (Kotlin + Jetpack Compose)** प्रकल्पाची सुरुवात आहे; Kivy/HTML demo नाही.

## या टप्प्यात प्रत्यक्ष असलेले
- Native Android app screen
- Android system document picker मधून video निवडणे
- निवडलेल्या व्हिडिओचे preview (Media3 ExoPlayer)
- पुढील features साठी स्पष्ट placeholders
- GitHub Actions workflow द्वारे debug APK build करण्याची सोय

## अजून तयार नसलेले
AI emotion recognition, automatic scene detection/cutting, context-aware SFX placement,
licensed sound library, B-roll search/placement, colour grading controls आणि final MP4
rendering हे अजून implement/test झालेले नाहीत. हा APK-ready पूर्ण editor नाही.

## Build
GitHub repository मध्ये हे files upload करून `Actions` मधून `Build Android APK` चालवा.
Workflow यशस्वी झाल्यावर `mat-majha-debug-apk` artifact मिळेल.

## पुढचा development milestone
Video import नंतर trim + scene split + preview timeline, मग export pipeline.
