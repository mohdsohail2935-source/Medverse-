# MedVerse – Global Healthcare Companion

MedVerse is an Android-first healthcare education and medication-organisation prototype built with Kotlin and Jetpack Compose.

## MVP 0.1.0
- Starter medicine guide plus online RxNorm ingredient catalogue (IN, PIN and MIN concepts), searchable when internet is available
- Interaction-safety screen that clearly states no verified interaction database is connected
- In-session medication reminder notes
- English/Hindi medical terminology glossary
- Educational safety notices

## Build
A GitHub Actions workflow builds a debug APK on pushes to `main` or by manual workflow dispatch. Open the repository's **Actions** tab and select the latest successful **Build MedVerse Android APK** run to download the `MedVerse-Android-debug` artifact.

## Medicine catalogue source
The online ingredient reference uses the U.S. National Library of Medicine (NLM) RxNorm API. RxNorm is U.S.-centric and does not represent a complete catalogue of medicines marketed in India or other countries. Catalogue entries are names for reference only; they do not include validated dosing, indications, contraindications, or treatment advice. This product uses publicly available data courtesy of the U.S. National Library of Medicine (NLM), National Institutes of Health, Department of Health and Human Services; NLM is not responsible for this product and does not endorse or recommend it.

## Important limitations
This is an early educational prototype, not a medical device or clinical decision-support system. It does not diagnose, prescribe, verify counterfeit medicines, provide a complete drug database, or determine whether drug combinations are safe. Reminder notes are not saved permanently and do not send notifications. Do not use the app to make treatment decisions. Consult a licensed healthcare professional and official local product information.

## Planned work
Verified country-specific medicine data, evidence-linked interaction checking, barcode/OCR scanning, encrypted health records, reliable reminders, localization, privacy/security review, and regulatory assessment before public release.
