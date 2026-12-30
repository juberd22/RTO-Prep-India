package org.rtolibre.app.data

object RtoDirectoryData {
    val statesAndUts: List<StateRtoInfo> = listOf(
        StateRtoInfo("AN", LocalizedText("Andaman & Nicobar Islands", "अंडमान और निकोबार द्वीप समूह"), listOf("AN-01", "AN-02"), LocalizedText("Port Blair", "पोर्ट ब्लेयर")),
        StateRtoInfo("AP", LocalizedText("Andhra Pradesh", "आंध्र प्रदेश"), listOf("AP-02", "AP-05", "AP-16", "AP-39", "AP-40"), LocalizedText("Amaravati", "अमरावती")),
        StateRtoInfo("AR", LocalizedText("Arunachal Pradesh", "अरुणाचल प्रदेश"), listOf("AR-01", "AR-02", "AR-06", "AR-11"), LocalizedText("Itanagar", "ईटानगर")),
        StateRtoInfo("AS", LocalizedText("Assam", "असम"), listOf("AS-01", "AS-02", "AS-06", "AS-11", "AS-25"), LocalizedText("Dispur", "दिसपुर")),
        StateRtoInfo("BR", LocalizedText("Bihar", "बिहार"), listOf("BR-01", "BR-02", "BR-06", "BR-10", "BR-11"), LocalizedText("Patna", "पटना")),
        StateRtoInfo("CG", LocalizedText("Chhattisgarh", "छत्तीसगढ़"), listOf("CG-04", "CG-07", "CG-10", "CG-12"), LocalizedText("Raipur", "रायपुर")),
        StateRtoInfo("CH", LocalizedText("Chandigarh", "चंडीगढ़"), listOf("CH-01", "CH-02", "CH-03", "CH-04"), LocalizedText("Chandigarh", "चंडीगढ़")),
        StateRtoInfo("DD", LocalizedText("Dadra & Nagar Haveli and Daman & Diu", "दादरा और नगर हवेली तथा दमन और दीव"), listOf("DD-01", "DD-02", "DD-03", "DN-09"), LocalizedText("Daman", "दमन")),
        StateRtoInfo("DL", LocalizedText("Delhi", "दिल्ली"), listOf("DL-01", "DL-02", "DL-03", "DL-04", "DL-08", "DL-10"), LocalizedText("New Delhi", "नई दिल्ली")),
        StateRtoInfo("GA", LocalizedText("Goa", "गोवा"), listOf("GA-01", "GA-03", "GA-05", "GA-07", "GA-08"), LocalizedText("Panaji", "पणजी")),
        StateRtoInfo("GJ", LocalizedText("Gujarat", "गुजरात"), listOf("GJ-01", "GJ-03", "GJ-05", "GJ-06", "GJ-10", "GJ-18"), LocalizedText("Gandhinagar", "गांधीनगर")),
        StateRtoInfo("HP", LocalizedText("Himachal Pradesh", "हिमाचल प्रदेश"), listOf("HP-01", "HP-03", "HP-12", "HP-24", "HP-38"), LocalizedText("Shimla", "शिमला")),
        StateRtoInfo("HR", LocalizedText("Haryana", "हरियाणा"), listOf("HR-01", "HR-03", "HR-06", "HR-10", "HR-26", "HR-51"), LocalizedText("Chandigarh", "चंडीगढ़")),
        StateRtoInfo("JH", LocalizedText("Jharkhand", "झारखंड"), listOf("JH-01", "JH-02", "JH-05", "JH-10"), LocalizedText("Ranchi", "रांची")),
        StateRtoInfo("JK", LocalizedText("Jammu & Kashmir", "जम्मू और कश्मीर"), listOf("JK-01", "JK-02", "JK-05", "JK-14"), LocalizedText("Srinagar / Jammu", "श्रीनगर / जम्मू")),
        StateRtoInfo("KA", LocalizedText("Karnataka", "कर्नाटक"), listOf("KA-01", "KA-02", "KA-03", "KA-05", "KA-09", "KA-19"), LocalizedText("Bengaluru", "बेंगलुरु")),
        StateRtoInfo("KL", LocalizedText("Kerala", "केरल"), listOf("KL-01", "KL-02", "KL-07", "KL-08", "KL-11"), LocalizedText("Thiruvananthapuram", "तिरुवनंतपुरम")),
        StateRtoInfo("LA", LocalizedText("Ladakh", "लद्दाख"), listOf("LA-01", "LA-02"), LocalizedText("Leh", "लेह")),
        StateRtoInfo("LD", LocalizedText("Lakshadweep", "लक्षद्वीप"), listOf("LD-01"), LocalizedText("Kavaratti", "कवरत्ती")),
        StateRtoInfo("MH", LocalizedText("Maharashtra", "महाराष्ट्र"), listOf("MH-01", "MH-02", "MH-04", "MH-12", "MH-14", "MH-31"), LocalizedText("Mumbai", "मुंबई")),
        StateRtoInfo("ML", LocalizedText("Meghalaya", "मेघालय"), listOf("ML-05", "ML-06", "ML-08", "ML-10"), LocalizedText("Shillong", "शिलांग")),
        StateRtoInfo("MN", LocalizedText("Manipur", "मणिपुर"), listOf("MN-01", "MN-02", "MN-06"), LocalizedText("Imphal", "इंफाल")),
        StateRtoInfo("MP", LocalizedText("Madhya Pradesh", "मध्य प्रदेश"), listOf("MP-04", "MP-07", "MP-09", "MP-13", "MP-20"), LocalizedText("Bhopal", "भोपाल")),
        StateRtoInfo("MZ", LocalizedText("Mizoram", "मिज़ोरम"), listOf("MZ-01", "MZ-02", "MZ-05"), LocalizedText("Aizawl", "आइज़ोल")),
        StateRtoInfo("NL", LocalizedText("Nagaland", "नागालैंड"), listOf("NL-01", "NL-07", "NL-10"), LocalizedText("Kohima", "कोहिमा")),
        StateRtoInfo("OD", LocalizedText("Odisha", "ओडिशा"), listOf("OD-02", "OD-05", "OD-07", "OD-14", "OD-33"), LocalizedText("Bhubaneswar", "भुवनेश्वर")),
        StateRtoInfo("PB", LocalizedText("Punjab", "पंजाब"), listOf("PB-02", "PB-03", "PB-08", "PB-10", "PB-11", "PB-65"), LocalizedText("Chandigarh", "चंडीगढ़")),
        StateRtoInfo("PY", LocalizedText("Puducherry", "पुदुचेरी"), listOf("PY-01", "PY-02", "PY-03", "PY-05"), LocalizedText("Puducherry", "पुदुचेरी")),
        StateRtoInfo("RJ", LocalizedText("Rajasthan", "राजस्थान"), listOf("RJ-01", "RJ-06", "RJ-14", "RJ-19", "RJ-20", "RJ-27"), LocalizedText("Jaipur", "जयपुर")),
        StateRtoInfo("SK", LocalizedText("Sikkim", "सिक्किम"), listOf("SK-01", "SK-02", "SK-03", "SK-04"), LocalizedText("Gangtok", "गंगटोक")),
        StateRtoInfo("TN", LocalizedText("Tamil Nadu", "तमिलनाडु"), listOf("TN-01", "TN-02", "TN-07", "TN-09", "TN-37", "TN-58"), LocalizedText("Chennai", "चेन्नई")),
        StateRtoInfo("TR", LocalizedText("Tripura", "त्रिपुरा"), listOf("TR-01", "TR-02", "TR-03", "TR-05"), LocalizedText("Agartala", "अगरतला")),
        StateRtoInfo("TS", LocalizedText("Telangana", "तेलंगाना"), listOf("TS-07", "TS-08", "TS-09", "TG-09", "TS-15"), LocalizedText("Hyderabad", "हैदराबाद")),
        StateRtoInfo("UK", LocalizedText("Uttarakhand", "उत्तराखंड"), listOf("UK-04", "UK-06", "UK-07", "UK-08", "UK-14"), LocalizedText("Dehradun", "देहरादून")),
        StateRtoInfo("UP", LocalizedText("Uttar Pradesh", "उत्तर प्रदेश"), listOf("UP-14", "UP-16", "UP-25", "UP-32", "UP-70", "UP-80"), LocalizedText("Lucknow", "लखनऊ")),
        StateRtoInfo("WB", LocalizedText("West Bengal", "पश्चिम बंगाल"), listOf("WB-01", "WB-02", "WB-06", "WB-12", "WB-26", "WB-74"), LocalizedText("Kolkata", "कोलकाता"))
    )

    val drivingLaws: List<DrivingLaw> = listOf(
        DrivingLaw(
            title = LocalizedText("Driving Without a Valid Licence", "वैध लाइसेंस के बिना वाहन चलाना"),
            section = "Sec. 181 MV Act",
            penalty = LocalizedText("₹5,000 fine", "₹5,000 जुर्माना"),
            detail = LocalizedText(
                "A person must hold a valid driving licence for the class of vehicle being driven. Learner's licence holders must display 'L' plates and be accompanied by a licensed driver.",
                "चलाए जा रहे वाहन की श्रेणी के अनुसार वैध ड्राइविंग लाइसेंस होना अनिवार्य है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Drunk Driving", "नशे में वाहन चलाना"),
            section = "Sec. 185 MV Act",
            penalty = LocalizedText("₹10,000 and/or 6 months jail (1st offence)", "₹10,000 और/या 6 माह की सजा (प्रथम अपराध)"),
            detail = LocalizedText(
                "Blood alcohol content exceeding 30 mg per 100 ml of blood is a punishable offence. Repeat offences carry higher fines up to ₹15,000 and up to 2 years imprisonment.",
                "प्रति 100 मि.ली. रक्त में 30 मि.ग्रा. से अधिक अल्कोहल पाया जाना दंडनीय अपराध है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Over-speeding", "तेज़ गति से वाहन चलाना"),
            section = "Sec. 183 MV Act",
            penalty = LocalizedText("₹1,000–₹2,000 (LMV) / ₹2,000–₹4,000 (Heavy)", "₹1,000–₹2,000 (छोटे वाहन) / ₹2,000–₹4,000 (भारी वाहन)"),
            detail = LocalizedText(
                "Exceeding posted speed limits risks lives and reduces braking reaction time.",
                "निर्धारित गति सीमा से अधिक गति से वाहन चलाना दंडनीय और जोखिम भरा है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Not Wearing Seat Belt", "सीट बेल्ट न लगाना"),
            section = "Sec. 194B MV Act",
            penalty = LocalizedText("₹1,000 fine", "₹1,000 जुर्माना"),
            detail = LocalizedText(
                "Seat belts are mandatory for the driver and passengers in vehicles equipped with seat belts, including rear seats.",
                "ड्राइवर और सीट बेल्ट वाले सभी यात्रियों (पिछली सीट सहित) के लिए सीट बेल्ट अनिवार्य है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Riding Without Helmet", "बिना हेलमेट दोपहिया चलाना"),
            section = "Sec. 194D MV Act",
            penalty = LocalizedText("₹1,000 fine + 3-month licence disqualification", "₹1,000 जुर्माना + 3 माह लाइसेंस निलंबन"),
            detail = LocalizedText(
                "BIS-certified protective headgear is mandatory for both the rider and pillion passenger above 4 years of age.",
                "चालक और पीछे बैठने वाले दोनों के लिए BIS प्रमाणित हेलमेट पहनना अनिवार्य है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Driving Without Insurance", "बिना बीमा वाहन चलाना"),
            section = "Sec. 196 MV Act",
            penalty = LocalizedText("₹2,000 (1st offence) / ₹4,000 (repeat)", "₹2,000 (प्रथम अपराध) / ₹4,000 (दोबारा)"),
            detail = LocalizedText(
                "At minimum, valid third-party motor insurance is mandatory on all public roads in India.",
                "सभी सार्वजनिक सड़कों पर कम से कम थर्ड-पार्टी वाहन बीमा अनिवार्य है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Dangerous Driving / Mobile Use", "खतरनाक ड्राइविंग / मोबाइल का उपयोग"),
            section = "Sec. 184 MV Act",
            penalty = LocalizedText("₹1,000–₹5,000 and/or up to 1 year jail", "₹1,000–₹5,000 और/या 1 वर्ष तक सजा"),
            detail = LocalizedText(
                "Using a handheld phone while driving, jumping red lights, or driving against one-way flow counts as dangerous driving.",
                "वाहन चलाते समय मोबाइल का उपयोग, लाल बत्ती तोड़ना या गलत दिशा में चलना खतरनाक ड्राइविंग है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Blocking Emergency Vehicles", "आपातकालीन वाहनों का रास्ता रोकना"),
            section = "Sec. 194E MV Act",
            penalty = LocalizedText("₹10,000 fine and/or 6 months jail", "₹10,000 जुर्माना और/या 6 माह की सजा"),
            detail = LocalizedText(
                "Always pull safely to the side to give free passage to ambulances, fire engines, and emergency vehicles.",
                "एम्बुलेंस और फायर ब्रिगेड जैसे आपातकालीन वाहनों को तुरंत सुरक्षित रास्ता दें।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("No Valid PUC Certificate", "वैध प्रदूषण प्रमाण पत्र (PUC) न होना"),
            section = "Sec. 190(2) MV Act",
            penalty = LocalizedText("Up to ₹10,000 fine", "₹10,000 तक जुर्माना"),
            detail = LocalizedText(
                "Vehicles older than one year from initial registration must carry a valid Pollution Under Control (PUC) certificate.",
                "पंजीकरण के एक वर्ष बाद प्रत्येक वाहन के पास वैध PUC प्रमाण पत्र होना अनिवार्य है।"
            )
        ),
        DrivingLaw(
            title = LocalizedText("Juvenile Offences", "नाबालिग द्वारा वाहन चलाना"),
            section = "Sec. 199A MV Act",
            penalty = LocalizedText("₹25,000 fine + 3 years jail for guardian", "अभिभावक पर ₹25,000 जुर्माना + 3 वर्ष सजा"),
            detail = LocalizedText(
                "The vehicle owner or guardian is held liable if a minor drives unlawfully. The vehicle's registration can be cancelled for 12 months.",
                "नाबालिग द्वारा अवैध रूप से वाहन चलाने पर वाहन मालिक/अभिभावक उत्तरदायी होंगे।"
            )
        )
    )
}
