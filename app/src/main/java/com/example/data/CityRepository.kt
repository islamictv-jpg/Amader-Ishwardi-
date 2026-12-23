package com.example.data

import com.example.model.CategoryItem
import com.example.model.CategoryType
import com.example.model.NoticeItem
import com.example.model.BannerItem
import com.example.model.ServiceEntry

object CityRepository {

    val categories = listOf(
        // Row 1
        CategoryItem("1", "ডাক্তার", "ic_medical_services", CategoryType.DOCTOR, 1),
        CategoryItem("2", "হাসপাতাল", "ic_local_hospital", CategoryType.HOSPITAL, 1),
        CategoryItem("3", "ডায়াগনস্টিক", "ic_biotech", CategoryType.DIAGNOSTIC, 1),
        CategoryItem("4", "ফার্মেসি", "ic_local_pharmacy", CategoryType.PHARMACY, 1),

        // Row 2
        CategoryItem("5", "ব্লাড ব্যাংক", "ic_bloodtype", CategoryType.BLOOD_BANK, 2),
        CategoryItem("6", "অ্যাম্বুলেন্স", "ic_emergency", CategoryType.AMBULANCE, 2),
        CategoryItem("7", "ফায়ার সার্ভিস", "ic_local_fire_department", CategoryType.FIRE_SERVICE, 2),
        CategoryItem("8", "থানা-পুলিশ", "ic_local_police", CategoryType.POLICE, 2),

        // Row 3
        CategoryItem("9", "বাসের সময়সূচি", "ic_directions_bus", CategoryType.BUS_SCHEDULE, 3),
        CategoryItem("10", "ট্রেনের সময়সূচি", "ic_train", CategoryType.TRAIN_SCHEDULE, 3),
        CategoryItem("11", "গাড়ি ভাড়া", "ic_car_rental", CategoryType.RENT_A_CAR, 3),
        CategoryItem("12", "কুরিয়ার সার্ভিস", "ic_local_shipping", CategoryType.COURIER, 3),

        // Row 4
        CategoryItem("13", "দর্শনীয় স্থান", "ic_landscape", CategoryType.TOURIST_SPOT, 4),
        CategoryItem("14", "শিক্ষা প্রতিষ্ঠান", "ic_school", CategoryType.EDUCATION, 4),
        CategoryItem("15", "টিউশন সেবা", "ic_menu_book", CategoryType.TUITION, 4),
        CategoryItem("16", "আইনজীবী", "ic_gavel", CategoryType.LAWYER, 4),

        // Row 5
        CategoryItem("17", "ক্রয়-বিক্রয়", "ic_storefront", CategoryType.BUY_SELL, 5),
        CategoryItem("18", "বাসা ভাড়া", "ic_home", CategoryType.TO_LET, 5),
        CategoryItem("19", "হোটেল ও রেস্টুরেন্ট", "ic_restaurant", CategoryType.HOTEL, 5),
        CategoryItem("20", "ইতিহাস ও ঐতিহ্য", "ic_history_edu", CategoryType.HISTORY, 5)
    )

    val notices = listOf(
        NoticeItem("1", "আমাদের ঈশ্বরদী পোর্টালে সবাইকে স্বাগতম। জরুরি প্রয়োজনে নিচের ক্যাটাগরিগুলো ব্যবহার করুন।", "আজ"),
        NoticeItem("2", "যেকোনো নতুন তথ্য বা জরুরি সংশোধনীর জন্য 'তথ্য দিন' মেনু ব্যবহার করুন।", "গতকাল"),
        NoticeItem("3", "ঈশ্বরদী পৌরসভা ও উপজেলা প্রশাসনের জরুরি হটলাইন নম্বর আপডেট করা হয়েছে।", "৩ দিন আগে")
    )

    val banners = listOf(
        BannerItem("1", "ऐতিহাসিক হার্ডিঞ্জ ব্রিজ", "ঈশ্বরদীর গৌরব ও ঐতিহ্য", "https://images.unsplash.com/photo-1590523277543-a94d2e4eb00b?auto=format&fit=crop&w=800&q=80"),
        BannerItem("2", "লালন শাহ সেতু", "পদ্মা নদীর ওপর সুন্দর সংযোগ", "https://images.unsplash.com/photo-1544735716-392fe2489ffa?auto=format&fit=crop&w=800&q=80"),
        BannerItem("3", "ঈশ্বরদী ইক্ষু গবেষণা ইনস্টিটিউট", "কৃষি উন্নয়নের কেন্দ্রবিন্দু", "https://images.unsplash.com/photo-1582213782179-e0d53f98f2ca?auto=format&fit=crop&w=800&q=80")
    )

    var serviceEntries = listOf(
        // Doctors
        ServiceEntry("d1", CategoryType.DOCTOR, "ডাঃ মোঃ আব্দুল লতিফ", "এমবিবিএস, এফসিপিএস (সার্জারি)", "ঈশ্বরদী উপজেলা স্বাস্থ্য কমপ্লেক্স", "01711223344", "সিনিয়র কনসালটেন্ট ও সার্জন", "সকাল ৯টা - দুপুর ২টা"),
        ServiceEntry("d2", CategoryType.DOCTOR, "ডাঃ ফারজানা ইয়াসমিন", "এমবিবিএস, বিসিএস (স্বাস্থ্য)", "পৌর গেট রোড, ঈশ্বরদী", "01811334455", "স্ত্রী ও প্রসূতি রোগ বিশেষজ্ঞ", "বিকাল ৪টা - রাত ৮টা"),
        ServiceEntry("d3", CategoryType.DOCTOR, "ডাঃ প্রলয় কুমার দাস", "এমবিবিএস, এমডি (মেডিসিন)", "স্টেশন রোড, ঈশ্বরদী", "01911445566", "মেডিসিন ও ডায়াবেটিস বিশেষজ্ঞ", "সকাল ১০টা - দুপুর ১টা"),

        // Hospitals
        ServiceEntry("h1", CategoryType.HOSPITAL, "ঈশ্বরদী উপজেলা স্বাস্থ্য কমপ্লেক্স", "সরকারি হাসপাতাল", "হাসপাতাল রোড, ঈশ্বরদী", "073165011", "জরুরি বিভাগ ২৪ ঘণ্টা খোলা থাকে", "২৪ ঘণ্টা"),
        ServiceEntry("h2", CategoryType.HOSPITAL, "পিপলস হসপিটাল এন্ড ডায়াগনস্টিক", "বেসরকারি ক্লিনিক", "স্টেশন রোড, ঈশ্বরদী", "01722334455", "আধুনিক অপারেশন থিয়েটার ও কেবিন সুবিধা", "২৪ ঘণ্টা"),

        // Diagnostic
        ServiceEntry("diag1", CategoryType.DIAGNOSTIC, "পপুলার ডায়াগনস্টিক সেন্টার", "প্যাথলজি ও ইমেজিং", "বানিয়াপাড়া, ঈশ্বরদী", "01733445566", "ডিজিটাল এক্স-রে, ইউএসজি, ইসিজি ও রক্ত পরীক্ষা", "সকাল ৮টা - রাত ১০টা"),
        ServiceEntry("diag2", CategoryType.DIAGNOSTIC, "মডার্ন ডায়াগনস্টিক ল্যাব", "রক্ত ও হরমোন পরীক্ষা", "চারি মাইল, ঈশ্বরদী", "01844556677", "কম খরচে নির্ভুল টেস্টের সুবিধা", "সকাল ৮টা - রাত ৯টা"),

        // Pharmacy
        ServiceEntry("p1", CategoryType.PHARMACY, "মেসার্স ভাই ভাই ফার্মেসি", "খুচরা ও পাইকারি ওষুধ", "স্টেশন বাজার, ঈশ্বরদী", "01755667788", "সকল প্রকার জেনুইন ওষুধ পাওয়া যায়", "সকাল ৮টা - রাত ১১টা"),
        ServiceEntry("p2", CategoryType.PHARMACY, "নিউ জীবন ফার্মেসি", "২৪ ঘণ্টা সেবা", "পৌর সুপার মার্কেট, ঈশ্বরদী", "01966778899", "জরুরি ওষুধ হোম ডেলিভারি", "২৪ ঘণ্টা"),

        // Blood Bank
        ServiceEntry("b1", CategoryType.BLOOD_BANK, "ঈশ্বরদী ব্লাড ডোনার ক্লাব", "স্বেচ্ছায় রক্তদাতা সংগঠন", "ঈশ্বরদী কলেজ রোড", "01777889900", "জরুরি মুহূর্তে রক্ত সংগ্রহ ও সরবরাহ", "২৪ ঘণ্টা"),
        ServiceEntry("b2", CategoryType.BLOOD_BANK, "রেড ক্রিসেন্ট ব্লাড ব্যাংক", "মানবিক সাহায্য সংস্থা", "উপজেলা চত্বর, ঈশ্বরদী", "01888990011", "নিরাপদ রক্ত পরিসঞ্চালন", "সকাল ৯টা - বিকাল ৫টা"),

        // Ambulance
        ServiceEntry("amb1", CategoryType.AMBULANCE, "আল-মদিনা এম্বুলেন্স সার্ভিস", "এসি ও নন-এসি এম্বুলেন্স", "স্টেশন রোড, ঈশ্বরদী", "01799001122", "দেশের যেকোনো প্রান্তে ২৪ ঘণ্টা সেবা", "২৪ ঘণ্টা"),
        ServiceEntry("amb2", CategoryType.AMBULANCE, "ঈশ্বরদী উপজেলা এম্বুলেন্স সেবা", "জরুরি মেডিকেল ট্রান্সপোর্ট", "হাসপাতাল গেট", "01800112233", "কম ভাড়ায় রোগী পরিবহন", "২৪ ঘণ্টা"),

        // Fire Service
        ServiceEntry("f1", CategoryType.FIRE_SERVICE, "ঈশ্বরদী ফায়ার সার্ভিস ও সিভিল ডিফেন্স", "ফায়ার স্টেশন", "ফায়ার সার্ভিস মোড়, ঈশ্বরদী", "01700112244", "আগুন নেভানো ও উদ্ধার কার্যক্রম", "২৪ ঘণ্টা"),

        // Police
        ServiceEntry("pol1", CategoryType.POLICE, "ঈশ্বরদী থানা", "থানা ও পুলিশ কন্ট্রোল রুম", "স্টেশন রোড, ঈশ্বরদী", "01320123456", "আইনশৃঙ্খলা রক্ষা ও সাধারণ ডায়েরি", "২৪ ঘণ্টা"),
        ServiceEntry("pol2", CategoryType.POLICE, "পাকশী হাইওয়ে পুলিশ ফাঁড়ি", "হাইওয়ে নিরাপত্তা", "পাকশী, ঈশ্বরদী", "01320654321", "সড়ক দুর্ঘটনা ও নিরাপত্তা সহায়তা", "২৪ ঘণ্টা"),

        // Bus Schedule
        ServiceEntry("bus1", CategoryType.BUS_SCHEDULE, "এসআর ট্রাভেলস", "ঢাকা - ঈশ্বরদী - রাজশাহী", "ঈশ্বরদী বাস টার্মিনাল", "01711002233", "এসি ও নন-এসি বাস প্রতিদিন ছেড়ে যায়", "সকাল ৬টা থেকে রাত ১০টা"),
        ServiceEntry("bus2", CategoryType.BUS_SCHEDULE, "কনফিডেন্স পরিবহন", "ঈশ্বরদী - পাবনা - কুষ্টিয়া", "বাইপাস মোড়", "01822334455", "নিয়মিত লোকাল ও এক্সপ্রেস বাস", "সকাল ৭টা - রাত ৯টা"),

        // Train Schedule
        ServiceEntry("tr1", CategoryType.TRAIN_SCHEDULE, "পদ্মা এক্সপ্রেস (ঢাকা রুট)", "ঈশ্বরদী জংশন", "ঈশ্বরদী রেলওয়ে জংশন", "0731-56012", "ঢাকা থেকে রাজশাহী চলাচলকারী আন্তঃনগর ট্রেন", "সকাল ৮:১৫ ও দুপুর ২:৩০"),
        ServiceEntry("tr2", CategoryType.TRAIN_SCHEDULE, "চিত্রা এক্সপ্রেস (খুলনা রুট)", "ঈশ্বরদী জংশন", "ঈশ্বরদী রেলওয়ে জংশন", "0731-56013", "খুলনা থেকে ঢাকা ট্রেন চলাচল", "দুপুর ১২:০০ ও রাত ৮:১০"),

        // Rent a Car
        ServiceEntry("car1", CategoryType.RENT_A_CAR, "ভাই ভাই কার রেন্টাল", "প্রাইভেট কার ও মাইক্রোবাস", "স্টেশন রোড", "01733442211", "বিয়ে ও ভ্রমণের জন্য গাড়ি ভাড়া দেওয়া হয়", "২৪ ঘণ্টা"),

        // Courier
        ServiceEntry("cou1", CategoryType.COURIER, "সুন্দরবন কুরিয়ার সার্ভিস", "পার্সেল ও ডকুমেন্ট ডেলিভারি", "বাজার রোড, ঈশ্বরদী", "01744556611", "নিরাপদে পার্সেল আদান-প্রদান", "সকাল ৯টা - রাত ৮টা"),
        ServiceEntry("cou2", CategoryType.COURIER, "সাফারি কুরিয়ার ও পার্সেল", "দ্রুত পার্সেল সেবা", "পৌর মার্কেট", "01855667722", "দেশব্যাপী হোম ডেলিভারি", "সকাল ৯টা - রাত ৮টা"),

        // Tourist Spot
        ServiceEntry("t1", CategoryType.TOURIST_SPOT, "হার্ডিঞ্জ ব্রিজ ও লালন শাহ সেতু", "ঐতিহাসিক ব্রিটিশ আমলের রেলসেতু", "পাকশী, ঈশ্বরদী", "0731-TOURIST", "পদ্মা নদীর সৌন্দর্য উপভোগের অন্যতম সেরা স্থান", "সার্বক্ষণিক উন্মুক্ত"),
        ServiceEntry("t2", CategoryType.TOURIST_SPOT, "ইক্ষু গবেষণা ইনস্টিটিউট প্রাঙ্গণ", "সবুজে ঘেরা সুন্দর পরিবেশ", "ঈশ্বরদী শহর", "0731-BSFRI", "বিশাল এলাকা জুড়ে বাগান ও গবেষণা কেন্দ্র", "সকাল ৯টা - বিকাল ৫টা"),

        // Education
        ServiceEntry("ed1", CategoryType.EDUCATION, "ঈশ্বরদী সরকারি কলেজ", "উচ্চ মাধ্যমিক ও ডিগ্রি কলেজ", "কলেজ রোড, ঈশ্বরদী", "0731-65123", "অঞ্চলের অন্যতম শ্রেষ্ঠ শিক্ষাপ্রতিষ্ঠান", "সকাল ৮টা - বিকাল ৪টা"),
        ServiceEntry("ed2", CategoryType.EDUCATION, "সরকারি এস.এম. মডেল হাই স্কুল", "মাধ্যমিক বিদ্যালয়", "স্টেশন রোড, ঈশ্বরদী", "0731-65456", "ঐতিহ্যবাহী বিদ্যালয়", "সকাল ৯টা - বিকাল ৪টা"),

        // Tuition
        ServiceEntry("tui1", CategoryType.TUITION, "ঈশ্বরদী টিউশন মিডিয়া", "গৃহশিক্ষক সরবরাহ", "শহর ও আশপাশ", "01788990022", "অভিজ্ঞ শিক্ষক দ্বারা সকল শ্রেণির টিউশন", "সকাল ৮টা - রাত ১০টা"),

        // Lawyer
        ServiceEntry("law1", CategoryType.LAWYER, "এ্যাডভোকেট মোঃ রফিকুল ইসলাম", "জজ কোর্ট, পাবনা / ঈশ্বরদী জোন", "ঈশ্বরদী আইনজীবী সমিতি ভবন", "01711998877", "দেওয়ানি ও ফৌজদারি মামলার অভিজ্ঞ আইনজীবী", "সকাল ১০টা - বিকাল ৪টা"),

        // Buy & Sell
        ServiceEntry("bs1", CategoryType.BUY_SELL, "ঈশ্বরদী অনলাইন হাট", "নতুন ও পুরানো সামগ্রী ক্রয়-বিক্রয়", "অনলাইন প্ল্যাটফর্ম", "01712345678", "মোবাইল, ল্যাপটপ, বাইক ও আসবাবপত্র বেচাকেনা", "২৪ ঘণ্টা"),

        // To-Let
        ServiceEntry("let1", CategoryType.TO_LET, "বাসা ভাড়া ও মেস তথ্য", "ফ্যামিলি ও ব্যাচেলর বাসা", "মাধবপুর, ঈশ্বরদী", "01823456789", "সুবিধাজনক স্থানে ফ্ল্যাট ও রুম ভাড়া দেওয়া হবে", "সকাল ৮টা - রাত ১০টা"),

        // Hotel
        ServiceEntry("hot1", CategoryType.HOTEL, "হোটেল রূপসা ইন্টারন্যাশনাল", "আবাসিক হোটেল ও রেস্তোরাঁ", "স্টেশন রোড, ঈশ্বরদী", "0731-65789", "নিরাপদ ও আরামদায়ক আবাসন ব্যবস্থা", "২৪ ঘণ্টা"),
        ServiceEntry("hot2", CategoryType.HOTEL, "পাকশী রিসোর্ট", "মনোরম পরিবেশ", "পাকশী, ঈশ্বরদী", "01934567890", "পরিবার নিয়ে অবকাশ যাপনের আধুনিক রিসোর্ট", "২৪ ঘণ্টা"),

        // History
        ServiceEntry("his1", CategoryType.HISTORY, "ঈশ্বরদীর ইতিহাস ও ঐতিহ্য", "পাকশী বিভাগীয় রেলওয়ে দপ্তর", "পাকশী, ঈশ্বরদী", "0731-HERITAGE", "ব্রিটিশ আমলের রেলওয়ে হেডকোয়ার্টার্সের গৌরবময় ইতিহাস", "সার্বক্ষণিক")
    )
}
