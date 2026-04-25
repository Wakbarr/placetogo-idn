package com.example.placetogo_idn.data.local

import com.example.placetogo_idn.domain.model.*

object SeedData {

    val provinces = listOf(
        Province(
            id = "sumatera-utara",
            name = "Sumatera Utara",
            imageUrl = "https://images.unsplash.com/photo-1598898574791-2ee1b2574a89?w=800",
            description = "Provinsi dengan keindahan Danau Toba yang memukau dan budaya Batak yang kaya.",
            placeCount = 3
        ),
        Province(
            id = "dki-jakarta",
            name = "DKI Jakarta",
            imageUrl = "https://images.unsplash.com/photo-1555899434-94d1368aa7af?w=800",
            description = "Ibukota Indonesia yang dinamis dengan ragam kuliner dan hiburan kelas dunia.",
            placeCount = 3
        ),
        Province(
            id = "jawa-barat",
            name = "Jawa Barat",
            imageUrl = "https://images.unsplash.com/photo-1596402184320-417e7178b2cd?w=800",
            description = "Surga alam Sunda dengan curug indah, kebun teh, dan kuliner khas yang menggugah selera.",
            placeCount = 3
        ),
        Province(
            id = "bali",
            name = "Bali",
            imageUrl = "https://images.unsplash.com/photo-1537996194471-e657df975ab4?w=800",
            description = "Pulau Dewata dengan pantai eksotis, sawah terasering, dan budaya Hindu yang unik.",
            placeCount = 3
        ),
        Province(
            id = "sulawesi-selatan",
            name = "Sulawesi Selatan",
            imageUrl = "https://images.unsplash.com/photo-1617118595802-22e8c5dd6fcb?w=800",
            description = "Keajaiban bawah laut Taman Nasional Bunaken dan kebudayaan Toraja yang memesona.",
            placeCount = 3
        )
    )

    val places = listOf(
        // ─── Sumatera Utara ────────────────────────────────────────────────
        Place(
            id = "danau-toba",
            provinceId = "sumatera-utara",
            name = "Danau Toba",
            category = PlaceCategory.WISATA,
            description = "Danau vulkanik terbesar di dunia dan terluas di Asia Tenggara. Dikelilingi oleh pegunungan hijau dan Pulau Samosir di tengahnya, menawarkan panorama yang tiada duanya.",
            address = "Kabupaten Samosir, Sumatera Utara",
            latitude = 2.6845,
            longitude = 98.8756,
            imageUrl = "https://images.unsplash.com/photo-1598898574791-2ee1b2574a89?w=800",
            rating = 4.8f,
            reviewCount = 2841,
            priceRange = PriceRange.CHEAP,
            distanceKm = 0.0,
            tags = listOf("danau", "alam", "budaya", "batak", "samosir")
        ),
        Place(
            id = "bukit-lawang",
            provinceId = "sumatera-utara",
            name = "Bukit Lawang",
            category = PlaceCategory.WISATA,
            description = "Pusat rehabilitasi orangutan Sumatera di tepi Sungai Bohorok. Petualangan trekking melalui hutan hujan tropis yang lebat dan bertemu orangutan liar.",
            address = "Kecamatan Bohorok, Langkat, Sumatera Utara",
            latitude = 3.5540,
            longitude = 98.1215,
            imageUrl = "https://images.unsplash.com/photo-1547471080-7cc2caa01a7e?w=800",
            rating = 4.6f,
            reviewCount = 1203,
            priceRange = PriceRange.MODERATE,
            distanceKm = 0.0,
            tags = listOf("trekking", "orangutan", "hutan", "wildlife")
        ),
        Place(
            id = "mie-gomak-sidikalang",
            provinceId = "sumatera-utara",
            name = "Mie Gomak Sidikalang",
            category = PlaceCategory.KULINER,
            description = "Kuliner khas Batak dengan mie tebal yang disajikan dengan bumbu khas andaliman. Rasa pedas dan segar yang memanjakan lidah.",
            address = "Jl. Sisingamangaraja, Sidikalang, Dairi",
            latitude = 2.7424,
            longitude = 98.3126,
            imageUrl = "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=800",
            rating = 4.4f,
            reviewCount = 876,
            priceRange = PriceRange.CHEAP,
            distanceKm = 0.0,
            tags = listOf("kuliner", "batak", "mie", "pedas", "khas")
        ),

        // ─── DKI Jakarta ───────────────────────────────────────────────────
        Place(
            id = "kota-tua-jakarta",
            provinceId = "dki-jakarta",
            name = "Kota Tua Jakarta",
            category = PlaceCategory.WISATA,
            description = "Kawasan bersejarah peninggalan era Batavia dengan arsitektur kolonial Belanda yang megah. Museum Fatahillah, sepeda ontel, dan kuliner kaki lima menjadi daya tarik utama.",
            address = "Jl. Fatahillah, Taman Sari, Jakarta Barat",
            latitude = -6.1348,
            longitude = 106.8134,
            imageUrl = "https://images.unsplash.com/photo-1555899434-94d1368aa7af?w=800",
            rating = 4.5f,
            reviewCount = 5632,
            priceRange = PriceRange.FREE,
            distanceKm = 0.0,
            tags = listOf("sejarah", "kolonial", "museum", "heritage", "budaya")
        ),
        Place(
            id = "hoka-hoka-bento-senayan",
            provinceId = "dki-jakarta",
            name = "Kafe Literasi Kemang",
            category = PlaceCategory.WFC,
            description = "Kafe premium di Kemang dengan koleksi buku lebih dari 3000 judul. WiFi kencang, colokan di setiap meja, dan menu kopi specialty yang memanjakan.",
            address = "Jl. Kemang Raya No. 45, Jakarta Selatan",
            latitude = -6.2615,
            longitude = 106.8142,
            imageUrl = "https://images.unsplash.com/photo-1554118811-1e0d58224f24?w=800",
            rating = 4.7f,
            reviewCount = 1834,
            priceRange = PriceRange.MODERATE,
            distanceKm = 0.0,
            tags = listOf("kafe", "wfc", "buku", "kopi", "wifi", "cozy")
        ),
        Place(
            id = "grand-indonesia",
            provinceId = "dki-jakarta",
            name = "Grand Indonesia",
            category = PlaceCategory.BELANJA,
            description = "Mall premium terbesar di Jakarta dengan lebih dari 500 gerai internasional dan lokal. Pilihan kuliner kelas dunia, bioskop IMAX, dan event tahunan yang selalu ramai.",
            address = "Jl. M.H. Thamrin No. 1, Menteng, Jakarta Pusat",
            latitude = -6.1953,
            longitude = 106.8219,
            imageUrl = "https://images.unsplash.com/photo-1519567770579-c2fc5836898d?w=800",
            rating = 4.6f,
            reviewCount = 7823,
            priceRange = PriceRange.EXPENSIVE,
            distanceKm = 0.0,
            tags = listOf("mall", "belanja", "premium", "kuliner", "bioskop")
        ),

        // ─── Jawa Barat ────────────────────────────────────────────────────
        Place(
            id = "kawah-putih",
            provinceId = "jawa-barat",
            name = "Kawah Putih",
            category = PlaceCategory.WISATA,
            description = "Danau kawah vulkanik dengan air berwarna hijau toska misterius dikelilingi pasir putih keabu-abuan. Suasana berkabut menciptakan pemandangan yang sangat unik dan fotogenik.",
            address = "Ciwidey, Bandung Selatan, Jawa Barat",
            latitude = -7.1656,
            longitude = 107.4019,
            imageUrl = "https://images.unsplash.com/photo-1596402184320-417e7178b2cd?w=800",
            rating = 4.7f,
            reviewCount = 3241,
            priceRange = PriceRange.MODERATE,
            distanceKm = 0.0,
            tags = listOf("kawah", "alam", "bandung", "vulkanik", "foto")
        ),
        Place(
            id = "nasi-timbel-warung-bumi-alit",
            provinceId = "jawa-barat",
            name = "Nasi Timbel Bumi Alit",
            category = PlaceCategory.KULINER,
            description = "Warung legendaris penyaji nasi timbel authentic Sunda sejak 1985. Nasi hangat dibungkus daun pisang, lengkap dengan lalapan, sambal, ayam goreng, dan ikan asin.",
            address = "Jl. Siliwangi No. 12, Bandung",
            latitude = -6.8981,
            longitude = 107.6191,
            imageUrl = "https://images.unsplash.com/photo-1512058564366-18510be2db19?w=800",
            rating = 4.5f,
            reviewCount = 2156,
            priceRange = PriceRange.CHEAP,
            distanceKm = 0.0,
            tags = listOf("sunda", "nasi timbel", "kuliner", "tradisional")
        ),
        Place(
            id = "dusun-bambu",
            provinceId = "jawa-barat",
            name = "Dusun Bambu",
            category = PlaceCategory.NONGKRONG,
            description = "Destinasi alam dan kuliner di kaki Gunung Burangrang. Area piknik dengan danau, saung-saung unik, playground anak, dan berbagai restoran dengan view alam yang memukau.",
            address = "Jl. Kolonel Masturi, Cisarua, Bandung Barat",
            latitude = -6.8012,
            longitude = 107.5521,
            imageUrl = "https://images.unsplash.com/photo-1501854140801-50d01698950b?w=800",
            rating = 4.6f,
            reviewCount = 4812,
            priceRange = PriceRange.MODERATE,
            distanceKm = 0.0,
            tags = listOf("alam", "nongkrong", "piknik", "instagramable", "keluarga")
        ),

        // ─── Bali ─────────────────────────────────────────────────────────
        Place(
            id = "ubud-rice-terrace",
            provinceId = "bali",
            name = "Tegalalang Rice Terrace",
            category = PlaceCategory.WISATA,
            description = "Sawah terasering ikonik di Ubud dengan sistem irigasi Subak kuno warisan UNESCO. Pagi hari adalah waktu terbaik untuk menikmati kabut tipis di antara hijau petak sawah.",
            address = "Tegalalang, Gianyar, Bali",
            latitude = -8.4312,
            longitude = 115.2779,
            imageUrl = "https://images.unsplash.com/photo-1537996194471-e657df975ab4?w=800",
            rating = 4.8f,
            reviewCount = 8921,
            priceRange = PriceRange.CHEAP,
            distanceKm = 0.0,
            tags = listOf("sawah", "ubud", "unesco", "foto", "alam")
        ),
        Place(
            id = "revolver-espresso-bali",
            provinceId = "bali",
            name = "Revolver Espresso",
            category = PlaceCategory.CAFE,
            description = "Salah satu kafe paling instagramable di Seminyak dengan lorong bambu yang unik. Specialty coffee dari biji pilihan, menu brunch internasional, dan suasana bohemian yang nyaman.",
            address = "Jl. Kayu Aya No. 3, Seminyak, Badung, Bali",
            latitude = -8.6921,
            longitude = 115.1612,
            imageUrl = "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?w=800",
            rating = 4.7f,
            reviewCount = 3456,
            priceRange = PriceRange.MODERATE,
            distanceKm = 0.0,
            tags = listOf("kafe", "kopi", "instagramable", "brunch", "seminyak")
        ),
        Place(
            id = "tanah-lot",
            provinceId = "bali",
            name = "Tanah Lot",
            category = PlaceCategory.WISATA,
            description = "Pura Hindu yang berdiri kokoh di atas batu karang di tepi laut. Sunset di Tanah Lot adalah salah satu momen paling indah yang bisa Anda saksikan di Bali.",
            address = "Beraban, Kediri, Tabanan, Bali",
            latitude = -8.6211,
            longitude = 115.0866,
            imageUrl = "https://images.unsplash.com/photo-1518548419970-58e3b4079ab2?w=800",
            rating = 4.9f,
            reviewCount = 12543,
            priceRange = PriceRange.CHEAP,
            distanceKm = 0.0,
            tags = listOf("pura", "sunset", "spiritual", "foto", "ikonik")
        ),

        // ─── Sulawesi Selatan ──────────────────────────────────────────────
        Place(
            id = "fort-rotterdam",
            provinceId = "sulawesi-selatan",
            name = "Fort Rotterdam",
            category = PlaceCategory.WISATA,
            description = "Benteng peninggalan Belanda dari abad ke-17 yang megah. Terdapat museum La Galigo dengan koleksi artefak sejarah Sulawesi yang sangat lengkap dan informatif.",
            address = "Jl. Ujung Pandang, Makassar, Sulawesi Selatan",
            latitude = -5.1333,
            longitude = 119.4065,
            imageUrl = "https://images.unsplash.com/photo-1617118595802-22e8c5dd6fcb?w=800",
            rating = 4.5f,
            reviewCount = 2134,
            priceRange = PriceRange.CHEAP,
            distanceKm = 0.0,
            tags = listOf("benteng", "sejarah", "museum", "kolonial", "makassar")
        ),
        Place(
            id = "coto-makassar-ana-bone",
            provinceId = "sulawesi-selatan",
            name = "Coto Makassar Ana Bone",
            category = PlaceCategory.KULINER,
            description = "Warung coto legendaris sejak 1970 yang menyajikan coto dengan kuah jernih dan daging sapi empuk. Disajikan dengan ketupat atau buras, cocok dinikmati pagi hari.",
            address = "Jl. Nusantara No. 47, Makassar",
            latitude = -5.1421,
            longitude = 119.4221,
            imageUrl = "https://images.unsplash.com/photo-1547592180-85f173990554?w=800",
            rating = 4.6f,
            reviewCount = 1876,
            priceRange = PriceRange.CHEAP,
            distanceKm = 0.0,
            tags = listOf("coto", "makassar", "kuliner", "sapi", "tradisional")
        ),
        Place(
            id = "tana-toraja",
            provinceId = "sulawesi-selatan",
            name = "Tana Toraja",
            category = PlaceCategory.WISATA,
            description = "Negeri di atas awan dengan tradisi pemakaman unik Rambu Solo, rumah adat Tongkonan, dan tebing batu yang dipenuhi kuburan kuno. Pengalaman budaya yang tak terlupakan.",
            address = "Kabupaten Toraja Utara, Sulawesi Selatan",
            latitude = -2.9845,
            longitude = 119.8814,
            imageUrl = "https://images.unsplash.com/photo-1591818508896-4748c2a23e12?w=800",
            rating = 4.9f,
            reviewCount = 3210,
            priceRange = PriceRange.MODERATE,
            distanceKm = 0.0,
            tags = listOf("budaya", "tradisi", "toraja", "unik", "petualangan")
        )
    )

    val reviews = listOf(
        Review("r1", "danau-toba", "Budi Santoso", "", 5.0f,
            "Danau Toba adalah surganya Indonesia. Airnya jernih, pemandangannya luar biasa, orang-orangnya ramah. Wajib dikunjungi!", "2024-11-15"),
        Review("r2", "danau-toba", "Siti Rahayu", "", 4.5f,
            "Pengalaman yang menakjubkan! Sunrise dari tepian danau sangat memukau. Hanya sedikit sampah yang perlu diperhatikan.", "2024-10-28"),
        Review("r3", "tegalalang-rice-terrace", "Ahmad Fauzi", "", 5.0f,
            "Sawah terasering Tegalalang adalah keajaiban alam. Datang pagi hari untuk menghindari keramaian dan mendapat foto terbaik.", "2024-12-01"),
        Review("r4", "tanah-lot", "Maya Indira", "", 5.0f,
            "Sunset di Tanah Lot adalah momen magis. Kami beruntung mendapat cuaca cerah. Pura yang indah dengan latar belakang samudra.", "2024-11-20"),
        Review("r5", "kawah-putih", "Rizky Pratama", "", 4.5f,
            "Kawah Putih selalu memukau setiap kali dikunjungi. Warna air yang kehijauan dan kabut tipis menciptakan suasana mistis.", "2024-12-10")
    )
}
