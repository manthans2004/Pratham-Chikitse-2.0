package com.example.pratham_chikitse.data

import com.example.pratham_chikitse.R

object EmergencyRepository {
    fun getEmergencies(): List<Emergency> = listOf(
        Emergency(
            id = "snake_bite",
            titleEn = "Snake Bite",
            titleKn = "ಹಾವು ಕಡಿತ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Keep Calm: Reassure the victim to keep their heart rate low.", "ಶಾಂತವಾಗಿರಿ: ವ್ಯಕ್ತಿಯನ್ನು ಗಾಬರಿಗೊಳಿಸಬೇಡಿ."),
                EmergencyStep("Immobilize: Keep the bitten limb still and below heart level.", "ನಿಶ್ಚಲವಾಗಿರಿಸಿ: ಕಚ್ಚಿದ ಭಾಗವನ್ನು ಅಲುಗಾಡಿಸಬೇಡಿ."),
                EmergencyStep("Remove Jewelry: Remove rings or tight clothing.", "ಆಭರಣಗಳನ್ನು ತೆಗೆಯಿರಿ: ಉಂಗುರ, ಬಿಗಿಯಾದ ಬಟ್ಟೆಯನ್ನು ತೆಗೆಯಿರಿ."),
                EmergencyStep("Do NOT use a tourniquet or cut the wound.", "ಮಾಡಬಾರದ್ದು: ಕತ್ತರಿಸಬೇಡಿ, ಬಿಗಿಯಾಗಿ ಕಟ್ಟಬೇಡಿ.", isCaution = true),
                EmergencyStep("Hospital: Get to a hospital immediately for antivenom.", "ಆಸ್ಪತ್ರೆ: ತಕ್ಷಣ ಹತ್ತಿರದ ಆಸ್ಪತ್ರೆಗೆ ಕರೆದೊಯ್ದು ಚಿಕಿತ್ಸೆ ಕೊಡಿಸಿ.")
            )
        ),
        Emergency(
            id = "choking",
            titleEn = "Choking",
            titleKn = "ಗಂಟಲಲ್ಲಿ ಆಹಾರ ಸಿಕ್ಕುವುದು",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Encourage Coughing: Ask them to cough it out.", "ಕೆಮ್ಮಲು ಪ್ರೋತ್ಸಾಹಿಸಿ: ಬಲವಾಗಿ ಕೆಮ್ಮಲು ಹೇಳಿ."),
                EmergencyStep("5 Back Blows: 5 sharp blows between shoulder blades.", "ಬೆನ್ನಿಗೆ ಹೊಡೆಯುವುದು: ಬೆನ್ನಿನ ಮಧ್ಯ ಭಾಗಕ್ಕೆ 5 ಬಾರಿ ಹೊಡೆಯಿರಿ."),
                EmergencyStep("5 Abdominal Thrusts: Pull upward above the navel.", "ಹೊಟ್ಟೆ ಒತ್ತುವ ವಿಧಾನ: ಹೊಕ್ಕುಳಿನ ಮೇಲೆ 5 ಬಾರಿ ಒತ್ತಿರಿ.")
            )
        ),
        Emergency(
            id = "burn",
            titleEn = "Burn",
            titleKn = "ಸುಟ್ಟ ಗಾಯ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Cool the Burn: Run cool tap water for 10–20 minutes.", "ತಣ್ಣೀರು ಹಾಕಿ: 10-20 ನಿಮಿಷ ಹರಿಯುವ ತಣ್ಣೀರಿನ ಕೆಳಗೆ ಹಿಡಿಯಿರಿ."),
                EmergencyStep("Remove Jewelry: Remove items before swelling starts.", "ಆಭರಣ ತೆಗೆಯಿರಿ: ಊತ ಬರುವ ಮುನ್ನ ತೆಗೆಯಿರಿ."),
                EmergencyStep("Do NOT use ice, butter, or toothpaste.", "ಹಚ್ಚಬೇಡಿ: ಐಸ್, ಬೆಣ್ಣೆ ಅಥವಾ ಟೂತ್‌ಪೇಸ್ಟ್ ಹಚ್ಚಬೇಡಿ.", isCaution = true)
            )
        ),
        Emergency(
            id = "heart_attack",
            titleEn = "Heart Attack",
            titleKn = "ಹೃದಯಾಘಾತ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Call 108: Immediately call emergency services.", "108ಕ್ಕೆ ಕರೆ ಮಾಡಿ: ತಕ್ಷಣ ಸಹಾಯಕ್ಕಾಗಿ ಕರೆ ಮಾಡಿ."),
                EmergencyStep("Sit and Rest: Keep them calm and sitting.", "ವಿಶ್ರಾಂತಿ ನೀಡಿ: ಒಂದು ಕಡೆ ಕೂರಿಸಿ ಶಾಂತಗೊಳಿಸಿ."),
                EmergencyStep("Aspirin: Have them chew one adult aspirin if not allergic.", "ಆಸ್ಪಿರಿನ್: ಅಲರ್ಜಿ ಇಲ್ಲದಿದ್ದರೆ ಮಾತ್ರೆ ನೀಡಿ.")
            )
        ),
        Emergency(
            id = "fracture",
            titleEn = "Fracture",
            titleKn = "ಮೂಳೆ ಮುರಿತ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Stop Bleeding: Apply pressure with clean cloth.", "ರಕ್ತಸ್ರಾವ ನಿಲ್ಲಿಸಿ: ಸ್ವಚ್ಛವಾದ ಬಟ್ಟೆಯಿಂದ ಒತ್ತಿ ಹಿಡಿಯಿರಿ."),
                EmergencyStep("Immobilize: Do NOT realign. Use a splint.", "ನಿಶ್ಚಲವಾಗಿರಿಸಿ: ಮೂಳೆ ಜೋಡಿಸಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ."),
                EmergencyStep("Apply Ice: Wrap ice in cloth to reduce swelling.", "ಐಸ್ ಪ್ಯಾಕ್: ಊತ ಕಡಿಮೆ ಮಾಡಲು ಐಸ್ ಹಚ್ಚಿ.")
            )
        ),
        Emergency(
            id = "electric_shock",
            titleEn = "Electric Shock",
            titleKn = "ವಿದ್ಯುತ್ ಆಘಾತ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Safety First: Do NOT touch the person until power is off.", "ಸುರಕ್ಷತೆ: ವಿದ್ಯುತ್ ಸಂಪರ್ಕ ಕಡಿತಗೊಳಿಸುವ ಮುನ್ನ ಮುಟ್ಟಬೇಡಿ.", isCaution = true),
                EmergencyStep("Turn off Power: Switch off the main supply.", "ವಿದ್ಯುತ್ ಆರಿಸಿ: ಮುಖ್ಯ ಸ್ವಿಚ್ ಆಫ್ ಮಾಡಿ."),
                EmergencyStep("Check Breathing: If not breathing, start CPR.", "ಉಸಿರಾಟ ಪರೀಕ್ಷಿಸಿ: ಉಸಿರಾಟ ಇಲ್ಲದಿದ್ದರೆ ಸಿಪಿಆರ್ ಆರಂಭಿಸಿ.")
            )
        ),
        Emergency(
            id = "bleeding",
            titleEn = "Severe Bleeding",
            titleKn = "ತೀವ್ರ ರಕ್ತಸ್ರಾವ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Direct Pressure: Press firmly with a clean cloth.", "ನೇರ ಒತ್ತಡ: ಸ್ವಚ್ಛ ಬಟ್ಟೆಯಿಂದ ಗಾಯದ ಮೇಲೆ ಒತ್ತಿ."),
                EmergencyStep("Elevate: Raise the wound above heart level.", "ಎತ್ತರಿಸಿ: ಗಾಯವಾದ ಭಾಗವನ್ನು ಹೃದಯದ ಮಟ್ಟಕ್ಕಿಂತ ಮೇಲೆತ್ತಿ."),
                EmergencyStep("Apply Bandage: Wrap firmly but not too tight.", "ಪಟ್ಟಿ ಕಟ್ಟಿ: ಗಾಯದ ಮೇಲೆ ಬಟ್ಟೆಯ ಪಟ್ಟಿ ಕಟ್ಟಿ.")
            )
        ),
        Emergency(
            id = "fever",
            titleEn = "High Fever",
            titleKn = "ತೀವ್ರ ಜ್ವರ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Cool Down: Use a damp cloth to sponge the body.", "ತಂಪುಗೊಳಿಸಿ: ಹಸಿ ಬಟ್ಟೆಯಿಂದ ಮೈ ಒರೆಸಿ."),
                EmergencyStep("Hydrate: Drink plenty of water or ORS.", "ನೀರು ಕುಡಿಸಿ: ಹೆಚ್ಚಿನ ಪ್ರಮಾಣದ ನೀರು ಅಥವಾ ಓಆರ್‌ಎಸ್ ನೀಡಿ."),
                EmergencyStep("Rest: Ensure the patient rests in a cool room.", "ವಿಶ್ರಾಂತಿ: ತಂಪಾದ ಕೋಣೆಯಲ್ಲಿ ವಿಶ್ರಾಂತಿ ಪಡೆಯಲು ಬಿಡಿ.")
            )
        ),
        Emergency(
            id = "heat_stroke",
            titleEn = "Heat Stroke",
            titleKn = "ಬಿಸಿಲಿನ ಹೊಡೆತ (ತಾಪಘಾತ)",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Move to Shade: Get the person out of the sun.", "ನೆರಳಿಗೆ ಕರೆತನ್ನಿ: ಬಿಸಿಲಿನಿಂದ ತಂಪಾದ ಜಾಗಕ್ಕೆ ತನ್ನಿ."),
                EmergencyStep("Cool Rapidly: Use cold water or ice packs.", "ವೇಗವಾಗಿ ತಂಪುಗೊಳಿಸಿ: ತಣ್ಣೀರು ಅಥವಾ ಐಸ್ ಪ್ಯಾಕ್ ಬಳಸಿ."),
                EmergencyStep("No Fluids if Unconscious: Do NOT force drinking.", "ಪ್ರಜ್ಞೆ ಇಲ್ಲದಿದ್ದರೆ ನೀರು ಕುಡಿಸಬೇಡಿ.", isCaution = true)
            )
        ),
        Emergency(
            id = "poisoning",
            titleEn = "Poisoning",
            titleKn = "ವಿಷಪ್ರಾಶನ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Identify Poison: Try to find the substance bottle.", "ವಿಷ ಗುರುತಿಸಿ: ಯಾವ ವಸ್ತು ಸೇವಿಸಿದ್ದಾರೆಂದು ತಿಳಿಯಿರಿ."),
                EmergencyStep("Call Hospital: Seek medical help immediately.", "ಆಸ್ಪತ್ರೆಗೆ ಕರೆ ಮಾಡಿ: ತಕ್ಷಣ ವೈದ್ಯಕೀಯ ಸಹಾಯ ಪಡೆಯಿರಿ."),
                EmergencyStep("Do NOT induce vomiting unless told by a doctor.", "ವಾಂತಿ ಮಾಡಿಸಬೇಡಿ: ವೈದ್ಯರ ಸಲಹೆ ಇಲ್ಲದೆ ವಾಂತಿ ಮಾಡಿಸಬೇಡಿ.", isCaution = true)
            )
        ),
        Emergency(
            id = "dog_bite",
            titleEn = "Dog Bite",
            titleKn = "ನಾಯಿ ಕಡಿತ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Wash Thoroughly: Use soap and running water for 15 mins.", "ತೊಳೆದು ಶುಚಿಗೊಳಿಸಿ: ಸೋಪು ಮತ್ತು ಹರಿಯುವ ನೀರಿನಲ್ಲಿ 15 ನಿಮಿಷ ತೊಳೆಯಿರಿ."),
                EmergencyStep("Apply Antibiotic: If available, apply ointment.", "ಮುಲಾಮು ಹಚ್ಚಿ: ಲಭ್ಯವಿದ್ದರೆ ಪ್ರತಿಜೀವಕ ಮುಲಾಮು ಹಚ್ಚಿ."),
                EmergencyStep("Vaccination: Visit a doctor for Rabies vaccine.", "ಲಸಿಕೆ: ರೇಬಿಸ್ ಲಸಿಕೆಗಾಗಿ ತಕ್ಷಣ ವೈದ್ಯರನ್ನು ಭೇಟಿ ಮಾಡಿ.")
            )
        ),
        Emergency(
            id = "bee_sting",
            titleEn = "Bee Sting",
            titleKn = "ಜೇನು ಹುಳ ಕಡಿತ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Remove Stinger: Scrape it out with a credit card.", "ಮುಳ್ಳು ತೆಗೆಯಿರಿ: ಕಾರ್ಡ್ ಬಳಸಿ ಮುಳ್ಳನ್ನು ಹೊರತೆಗೆಯಿರಿ."),
                EmergencyStep("Wash Area: Clean with soap and water.", "ತೊಳೆಯಿರಿ: ಸೋಪು ಮತ್ತು ನೀರಿನಿಂದ ಸ್ವಚ್ಛಗೊಳಿಸಿ."),
                EmergencyStep("Apply Ice: Reduce swelling and pain with ice.", "ಐಸ್ ಹಚ್ಚಿ: ಊತ ಮತ್ತು ನೋವು ಕಡಿಮೆ ಮಾಡಲು ಐಸ್ ಬಳಸಿ.")
            )
        ),
        Emergency(
            id = "eye_injury",
            titleEn = "Eye Injury",
            titleKn = "ಕಣ್ಣಿನ ಗಾಯ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Do NOT rub: Rubing can cause more damage.", "ಕಣ್ಣು ಉಜ್ಜಬೇಡಿ: ಉಜ್ಜಿದರೆ ಗಾಯ ಉಲ್ಬಣಿಸಬಹುದು.", isCaution = true),
                EmergencyStep("Flush Eye: Use clean water to rinse gently.", "ಕಣ್ಣು ತೊಳೆಯಿರಿ: ಸ್ವಚ್ಛ ನೀರಿನಿಂದ ನಿಧಾನವಾಗಿ ತೊಳೆಯಿರಿ."),
                EmergencyStep("Cover Eye: Use a clean shield or pad and see a doctor.", "ಕಣ್ಣು ಮುಚ್ಚಿ: ಸ್ವಚ್ಛ ಬಟ್ಟೆಯಿಂದ ಮುಚ್ಚಿ ವೈದ್ಯರ ಬಳಿ ಹೋಗಿ.")
            )
        ),
        Emergency(
            id = "nose_bleed",
            titleEn = "Nose Bleed",
            titleKn = "ಮೂಗಿನಲ್ಲಿ ರಕ್ತಸ್ರಾವ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Lean Forward: Do NOT lean back as blood may go to throat.", "ಮುಂದೆ ಬಾಗಿ: ಹಿಂದೆ ಬಾಗಬೇಡಿ; ರಕ್ತ ಗಂಟಲಿಗೆ ಹೋಗಬಹುದು.", isCaution = true),
                EmergencyStep("Pinch Nose: Pinch the soft part for 10 minutes.", "ಮೂಗು ಒತ್ತಿ ಹಿಡಿಯಿರಿ: ಮೃದುವಾದ ಭಾಗವನ್ನು 10 ನಿಮಿಷ ಒತ್ತಿ ಹಿಡಿಯಿರಿ."),
                EmergencyStep("Sit Upright: Keeps pressure low in the veins.", "ನೆಟ್ಟಗೆ ಕುಳಿತುಕೊಳ್ಳಿ: ರಕ್ತದೊತ್ತಡ ಕಡಿಮೆ ಮಾಡಲು ನೆಟ್ಟಗೆ ಕುಳಿತುಕೊಳ್ಳಿ.")
            )
        ),
        Emergency(
            id = "sprain",
            titleEn = "Sprain",
            titleKn = "ನರ ಉಳುಕು",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Rest: Avoid activities that cause pain.", "ವಿಶ್ರಾಂತಿ: ನೋವಿರುವ ಭಾಗಕ್ಕೆ ವಿಶ್ರಾಂತಿ ನೀಡಿ."),
                EmergencyStep("Ice: Apply ice for 15-20 mins every few hours.", "ಐಸ್ ಹಚ್ಚಿ: ಪ್ರತಿ ಕೆಲವು ಗಂಟೆಗೊಮ್ಮೆ ಐಸ್ ಹಚ್ಚಿ."),
                EmergencyStep("Compression: Use an elastic bandage.", "ಪಟ್ಟಿ ಕಟ್ಟಿ: ಎಲಾಸ್ಟಿಕ್ ಬ್ಯಾಂಡೇಜ್ ಬಳಸಿ ಸುತ್ತಿರಿ.")
            )
        ),
        Emergency(
            id = "fainting",
            titleEn = "Fainting",
            titleKn = "ಪ್ರಜ್ಞೆ ತಪ್ಪುವುದು",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Lay on Back: Raise feet above heart level.", "ಮಲಗಿಸಿ: ಕಾಲನ್ನು ಹೃದಯದ ಮಟ್ಟಕ್ಕಿಂತ ಮೇಲೆತ್ತಿ ಮಲಗಿಸಿ."),
                EmergencyStep("Check Breathing: Ensure airway is clear.", "ಉಸಿರಾಟ ಪರೀಕ್ಷಿಸಿ: ಗಾಳಿ ಸುಲಭವಾಗಿ ಆಡುತ್ತಿದೆಯೇ ಎಂದು ನೋಡಿ."),
                EmergencyStep("Loosen Clothing: Loosen belts or collars.", "ಬಟ್ಟೆ ಸಡಿಲಗೊಳಿಸಿ: ಬೆಲ್ಟ್ ಅಥವಾ ಕಾಲರ್ ಸಡಿಲಗೊಳಿಸಿ.")
            )
        ),
        Emergency(
            id = "seizure",
            titleEn = "Seizure",
            titleKn = "ಫಿಟ್ಸ್ (ಸೆಳೆತ)",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Safety: Move hard objects away from them.", "ಸುರಕ್ಷತೆ: ಅಕ್ಕಪಕ್ಕವಿರುವ ಗಟ್ಟಿ ವಸ್ತುಗಳನ್ನು ದೂರ ಸರಿಸಿ."),
                EmergencyStep("Do NOT Restrain: Do NOT hold them down.", "ತಡೆಯಬೇಡಿ: ವ್ಯಕ್ತಿಯನ್ನು ಬಲವಂತವಾಗಿ ಹಿಡಿಯಬೇಡಿ.", isCaution = true),
                EmergencyStep("Side Position: Once over, turn them on their side.", "ಪಾರ್ಶ್ವಕ್ಕೆ ಮಲಗಿಸಿ: ಸೆಳೆತ ನಿಂತ ನಂತರ ಪಕ್ಕಕ್ಕೆ ಮಲಗಿಸಿ.")
            )
        ),
        Emergency(
            id = "drowning",
            titleEn = "Drowning",
            titleKn = "ನೀರಿನಲ್ಲಿ ಮುಳುಗುವುದು",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Rescue Safely: Use a rope or stick, do NOT jump in blindly.", "ಸುರಕ್ಷಿತವಾಗಿ ರಕ್ಷಿಸಿ: ಹಗ್ಗ ಅಥವಾ ಕೋಲು ಬಳಸಿ, ನೀರಿಗೆ ಹಾರಬೇಡಿ.", isCaution = true),
                EmergencyStep("Check Breathing: Start rescue breaths if needed.", "ಉಸಿರಾಟ ಪರೀಕ್ಷಿಸಿ: ಅಗತ್ಯವಿದ್ದರೆ ಕೃತಕ ಉಸಿರಾಟ ನೀಡಿ."),
                EmergencyStep("Keep Warm: Remove wet clothes and cover them.", "ಬೆಚ್ಚಗೆ ಇರಿಸಿ: ಒದ್ದೆ ಬಟ್ಟೆ ತೆಗೆದು ಹೊದಿಕೆ ಹೊದಿಸಿ.")
            )
        ),
        Emergency(
            id = "head_injury",
            titleEn = "Head Injury",
            titleKn = "ತಲೆಗೆ ಪೆಟ್ಟು",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Keep Still: Minimize neck movement.", "ಸ್ಥಿರವಾಗಿರಿ: ಕುತ್ತಿಗೆ ಅಥವಾ ತಲೆಯನ್ನು ಅಲುಗಾಡಿಸಬೇಡಿ."),
                EmergencyStep("Control Bleeding: Apply light pressure.", "ರಕ್ತಸ್ರಾವ ನಿಯಂತ್ರಿಸಿ: ಲಘು ಒತ್ತಡದೊಂದಿಗೆ ರಕ್ತ ನಿಲ್ಲಿಸಿ."),
                EmergencyStep("Watch for Vomiting: If unconscious, turn on side.", "ವಾಂತಿ ಗಮನಿಸಿ: ಪ್ರಜ್ಞೆ ಇಲ್ಲದಿದ್ದರೆ ಪಕ್ಕಕ್ಕೆ ತಿರುಗಿಸಿ ಮಲಗಿಸಿ.")
            )
        ),
        Emergency(
            id = "diabetic_emergency",
            titleEn = "Diabetic Emergency",
            titleKn = "ಮಧುಮೇಹ ತುರ್ತುಸ್ಥಿತಿ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Give Sugar: If conscious, give fruit juice or candy.", "ಸಕ್ಕರೆ ನೀಡಿ: ಪ್ರಜ್ಞೆ ಇದ್ದರೆ ಜ್ಯೂಸ್ ಅಥವಾ ಚಾಕೊಲೇಟ್ ನೀಡಿ."),
                EmergencyStep("Sit Down: Have the person rest.", "ಕುಳಿತುಕೊಳ್ಳಲು ಹೇಳಿ: ವ್ಯಕ್ತಿಯನ್ನು ವಿಶ್ರಾಂತಿ ಪಡೆಯಲು ಬಿಡಿ."),
                EmergencyStep("Call Doctor: If no improvement in 10 mins.", "ವೈದ್ಯರನ್ನು ಭೇಟಿ ಮಾಡಿ: 10 ನಿಮಿಷದಲ್ಲಿ ಚೇತರಿಸದಿದ್ದರೆ ವೈದ್ಯರಿಗೆ ತಿಳಿಸಿ.")
            )
        ),
        Emergency(
            id = "asthma_attack",
            titleEn = "Asthma Attack",
            titleKn = "ಆಸ್ತಮಾ ದಾಳಿ",
            iconRes = android.R.drawable.ic_menu_help,
            steps = listOf(
                EmergencyStep("Sit Upright: Help them sit and breathe.", "ನೆಟ್ಟಗೆ ಕೂರಿಸಿ: ಉಸಿರಾಡಲು ಅನುಕೂಲವಾಗುವಂತೆ ನೆಟ್ಟಗೆ ಕೂರಿಸಿ."),
                EmergencyStep("Use Inhaler: Help them use their blue reliever inhaler.", "ಇನ್ಹೇಲರ್ ಬಳಸಿ: ಅವರ ಇನ್ಹೇಲರ್ ಬಳಸಲು ಸಹಾಯ ಮಾಡಿ."),
                EmergencyStep("Keep Calm: Anxiety makes breathing harder.", "ಶಾಂತವಾಗಿರಿ: ಗಾಬರಿಯಾದರೆ ಉಸಿರಾಟ ಇನ್ನಷ್ಟು ಕಷ್ಟವಾಗುತ್ತದೆ.")
            )
        )
    )

    fun getSimulatedHospitals(): List<Hospital> = listOf(
        Hospital("City Emergency Center", "Main Road, Gandhi Nagar", "080-1234567", "1.2 km"),
        Hospital("Life Care Hospital", "1st Cross, Jayanagar", "080-7654321", "3.5 km"),
        Hospital("St. Mary's Trauma Care", "Outer Ring Road", "080-1122334", "5.0 km")
    )
}
