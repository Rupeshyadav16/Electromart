package com.example.data

import androidx.compose.ui.graphics.vector.ImageVector

data class Specification(
    val group: String,
    val key: String,
    val value: String
)

data class ProductVariant(
    val id: String,
    val name: String, // e.g., "Deep Purple, 256GB"
    val priceDelta: Double, // price difference from regular price
    val stock: Int,
    val colorHex: String? = null
)

data class Review(
    val id: String,
    val author: String,
    val rating: Int,
    val title: String,
    val comment: String,
    val date: String,
    val isVerified: Boolean = true,
    val helpfulCount: Int = 0
)

data class Category(
    val id: String,
    val name: String,
    val iconName: String, // e.g., "phone", "laptop", "watch"
    val bannerUrl: String
)

data class Product(
    val id: String,
    val name: String,
    val regularPrice: Double,
    val salePrice: Double,
    val stockQuantity: Int,
    val categoryId: String,
    val brandName: String,
    val shortDesc: String,
    val description: String,
    val highlights: List<String>,
    val imageUrls: List<String>, // multiple images for swipe gallery
    val specs: List<Specification>,
    val variants: List<ProductVariant>,
    val reviews: List<Review>,
    val rating: Double = reviews.map { it.rating }.average().let { if (it.isNaN()) 4.5 else it },
    val isFeatured: Boolean = false,
    val isNewArrival: Boolean = false,
    val isBestSeller: Boolean = false,
    val discountPercent: Int = (((regularPrice - salePrice) / regularPrice) * 100).toInt()
)

object MockData {
    val categories = listOf(
        Category("cables", "Premium Cables", "cable", "https://images.unsplash.com/photo-1541660724482-622c21417f54?auto=format&fit=crop&q=80&w=400"),
        Category("chargers", "Fast Chargers", "charger", "https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&q=80&w=400"),
        Category("covers", "Covers & Armor", "cover", "https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=400"),
        Category("wearables", "Smart Watches", "watch", "https://images.unsplash.com/photo-1542496658-e33a6d0d50f6?auto=format&fit=crop&q=80&w=400"),
        Category("audio", "Audio Accessories", "headphones", "https://images.unsplash.com/photo-1590658268037-6bf12165a8df?auto=format&fit=crop&q=80&w=400")
    )

    private val baseProducts = listOf(
        // === PREMIUM CABLES (5 Base) ===
        Product(
            id = "cab_1",
            name = "boAt Rugged Type-C Braided Cable",
            regularPrice = 599.0,
            salePrice = 299.0,
            stockQuantity = 120,
            categoryId = "cables",
            brandName = "boAt",
            shortDesc = "1.5 Meter military-grade braided Type-C cable.",
            description = "Durable, high-speed charging and sync cable wrapped in military-grade double braided nylon thread. Optimized for 3A super fast charging power flows.",
            highlights = listOf("1.5 Meter convenient length", "3A Fast Charging support", "Tangle-free double-braided nylon exterior"),
            imageUrls = listOf("https://images.unsplash.com/photo-1541660724482-622c21417f54?auto=format&fit=crop&q=80&w=400"),
            specs = listOf(Specification("General", "Length", "1.5m"), Specification("General", "Max Output", "15W (5V/3A)")),
            variants = emptyList(),
            reviews = listOf(Review("rev_cab_1", "Aryan S.", 5, "Highly Durable", "Superb toughness, still works like new after 6 months.", "2026-06-15")),
            isFeatured = true,
            isBestSeller = true
        ),
        Product(
            id = "cab_2",
            name = "Spigen DuraSync USB-C to Lightning Cable",
            regularPrice = 999.0,
            salePrice = 499.0,
            stockQuantity = 80,
            categoryId = "cables",
            brandName = "Spigen",
            shortDesc = "MFi Certified premium Lightning backup sync cord.",
            description = "Ergonomic Apple MFi certified cable to securely charge your iPhones. Resistant to bending stress upto 10,000 deep angles.",
            highlights = listOf("Apple MFi Certified safe chip", "Reinforced connector joints", "Supports 18W fast Power Delivery"),
            imageUrls = listOf("https://images.unsplash.com/photo-1541660724482-622c21417f54?auto=format&fit=crop&q=80&w=400"),
            specs = listOf(Specification("General", "Type", "USB-C to Lightning"), Specification("Specs", "Certification", "MFi Apple certified")),
            variants = emptyList(),
            reviews = emptyList(),
            isNewArrival = true
        ),
        Product(
            id = "cab_3",
            name = "Ambrane 3-in-1 Multi-Charging Cable",
            regularPrice = 699.0,
            salePrice = 349.0,
            stockQuantity = 150,
            categoryId = "cables",
            brandName = "Ambrane",
            shortDesc = "Charge Type-C, Micro-USB, and Lightning at once.",
            description = "An excellent single cord designed to fulfill all family charging requirements. Durable braided exterior maintains concurrent output parameters.",
            highlights = listOf("Triple connections", "Highly reliable nylon braiding", "Smart current regulator board"),
            imageUrls = listOf("https://images.unsplash.com/photo-1541660724482-622c21417f54?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList(),
            isBestSeller = true
        ),
        Product(
            id = "cab_4",
            name = "Portronics Key-ring Micro USB Cable",
            regularPrice = 299.0,
            salePrice = 149.0,
            stockQuantity = 250,
            categoryId = "cables",
            brandName = "Portronics",
            shortDesc = "Compact pocket cable bound onto active key ring.",
            description = "Carry charging backup everywhere. Features lightweight magnetic locking tabs to transform the cable into a premium functional keychain.",
            highlights = listOf("Ultra portable keychain layout", "Micro-USB smart connectivity", "Magnetic safe lock mechanism"),
            imageUrls = listOf("https://images.unsplash.com/photo-1541660724482-622c21417f54?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "cab_5",
            name = "OnePlus Warp Charge Premium Red Cable",
            regularPrice = 799.0,
            salePrice = 399.0,
            stockQuantity = 90,
            categoryId = "cables",
            brandName = "OnePlus",
            shortDesc = "Official OnePlus signature high-output charging cord.",
            description = "Original trademark heavy silicone red cable from OnePlus. Optimized for Ultra Warp and SuperVOOC flashing speeds.",
            highlights = listOf("High performance copper core", "Classic OnePlus signature red styling", "Flat tangle resistant shape design"),
            imageUrls = listOf("https://images.unsplash.com/photo-1541660724482-622c21417f54?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),

        // === FAST CHARGERS (5 Base) ===
        Product(
            id = "cha_1",
            name = "Stuffcool GaN 33W Fast Charger",
            regularPrice = 1999.0,
            salePrice = 999.0,
            stockQuantity = 110,
            categoryId = "chargers",
            brandName = "Stuffcool",
            shortDesc = "Super premium pocket-sized adaptive fast GaN power.",
            description = "Harness Gallium Nitride efficiency in a microscopic size. Seamlessly charges devices without generating any thermal load.",
            highlights = listOf("Gallium Nitride high-frequency chip", "33W Type-C Power Delivery", "Extremely portable layout travel cube"),
            imageUrls = listOf("https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&q=80&w=400"),
            specs = listOf(Specification("General", "Technology", "GaN Power"), Specification("Output", "Max Power", "33 Watts")),
            variants = emptyList(),
            reviews = listOf(Review("rev_cha_1", "Nitesh P.", 5, "Extremely tiny", "Powers my phone in under an hour. No heating at all!", "2026-06-11")),
            isFeatured = true,
            isBestSeller = true
        ),
        Product(
            id = "cha_2",
            name = "Mi 10W Safe Dual-Port Wall Charger",
            regularPrice = 499.0,
            salePrice = 299.0,
            stockQuantity = 200,
            categoryId = "chargers",
            brandName = "Mi",
            shortDesc = "Highly safe daily adapter with dual USB outlets.",
            description = "Dual outputs to charge two smartphones together. Reliable circuitry checks prevent voltage spikes for absolute hardware protection.",
            highlights = listOf("Dual USB-A concurrent charge ports", "Multiple protection layers", "Matte visual finish skin"),
            imageUrls = listOf("https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "cha_3",
            name = "Ambrane 18W QC3.0 Fast Car Charger",
            regularPrice = 599.0,
            salePrice = 349.0,
            stockQuantity = 140,
            categoryId = "chargers",
            brandName = "Ambrane",
            shortDesc = "Rapid charging socket adapter for car dashboards.",
            description = "Robust metal plug body slides snugly inside accessory ports. Powers devices with Quick Charge 3.0 mechanics on commutes.",
            highlights = listOf("Qualcomm Quick Charge 3.0", "Heat resistant bullet casing", "Smart LED power indicator ring"),
            imageUrls = listOf("https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "cha_4",
            name = "OnePlus SUPERVOOC 80W Charger",
            regularPrice = 2499.0,
            salePrice = 1499.0,
            stockQuantity = 60,
            categoryId = "chargers",
            brandName = "OnePlus",
            shortDesc = "High output Flash Warp wall adapter.",
            description = "Power up flagship OnePlus models instantly. Delivers 80W ultra flows safely using intelligent chip controls.",
            highlights = listOf("80W max VOOC power rating", "In-built security thermal fuses", "Robust build design aesthetics"),
            imageUrls = listOf("https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList(),
            isNewArrival = true
        ),
        Product(
            id = "cha_5",
            name = "Portronics Wireless Charging Pad 15W",
            regularPrice = 1299.0,
            salePrice = 699.0,
            stockQuantity = 95,
            categoryId = "chargers",
            brandName = "Portronics",
            shortDesc = "Sleek wireless inductive drop charging coaster.",
            description = "Say goodbye to charging plug actions. Lay any Qi-compatible smartphone on this non-slip circular plate to charge securely.",
            highlights = listOf("Qi certified wireless 15W rating", "Slim dynamic profile aesthetics", "Anti-slide rubber base grips"),
            imageUrls = listOf("https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),

        // === COVERS & ARMOR (5 Base) ===
        Product(
            id = "cov_1",
            name = "Spigen Liquid Crystal Case",
            regularPrice = 999.0,
            salePrice = 499.0,
            stockQuantity = 130,
            categoryId = "covers",
            brandName = "Spigen",
            shortDesc = "Completely transparent non-yellowing soft TPU casing.",
            description = "Maintain your premium smartphone look. Engineered with micro-dot patterns that prevent moist rainbow smudges behind cover backings.",
            highlights = listOf("100% crystal clear TPU formula", "Reinforced corner bumper bubbles", "Raised bezel lips protect cameras"),
            imageUrls = listOf("https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=400"),
            specs = listOf(Specification("General", "Material", "Flexible TPU"), Specification("Protection", "Feature", "Air Cushion")),
            variants = listOf(
                ProductVariant("cov_1_v1", "For iPhone 15 / Pro", 0.0, 50),
                ProductVariant("cov_1_v2", "For Samsung Galaxy S24", 0.0, 40)
            ),
            reviews = emptyList(),
            isFeatured = true,
            isBestSeller = true
        ),
        Product(
            id = "cov_2",
            name = "Unigen Magnetic Leather Card Shell",
            regularPrice = 1499.0,
            salePrice = 799.0,
            stockQuantity = 75,
            categoryId = "covers",
            brandName = "Unigen",
            shortDesc = "Elegant leather sheath with in-built card sleeve.",
            description = "Drape your cellular device in vegan leather look. Fits cash card or ID inside integrated snug slot securely on the back panel.",
            highlights = listOf("Premium Vegan Leather styling", "Integrated secure card pocket", "Compatible with magnetic car docks"),
            imageUrls = listOf("https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "cov_3",
            name = "Realme Soft-Touch Gel Bumper Case",
            regularPrice = 399.0,
            salePrice = 199.0,
            stockQuantity = 180,
            categoryId = "covers",
            brandName = "Realme",
            shortDesc = "Vibrant silicon colors shield with velvet dynamic core.",
            description = "Extremely soft silicone cover that repels fingerprints and spills easily. Inside soft flannel layer prevents cellular body scratches.",
            highlights = listOf("Liquid silicone soft surface finish", "Internal soft microfiber padding", "Snug lightweight button mappings"),
            imageUrls = listOf("https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "cov_4",
            name = "Ringke Onyx rugged Military Armor",
            regularPrice = 1199.0,
            salePrice = 649.0,
            stockQuantity = 90,
            categoryId = "covers",
            brandName = "Ringke",
            shortDesc = "Ultimate shockproof robust carbon armor guard.",
            description = "Drop your cell safely and tension free. Matte granular styling texture resists slippage, heavy shock absorb borders dampen ground IMPACTS.",
            highlights = listOf("Heavy Drop-Tested military casing", "Anti-skid granular tactical grip", "Built-in lanyard attachment loops"),
            imageUrls = listOf("https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList(),
            isNewArrival = true
        ),
        Product(
            id = "cov_5",
            name = "DailyObjects Minimalist Sleek Skin",
            regularPrice = 599.0,
            salePrice = 299.0,
            stockQuantity = 150,
            categoryId = "covers",
            brandName = "DailyObjects",
            shortDesc = "Ultra thin visual wrapper avoiding any cellular bulk.",
            description = "Fabulous protective shield measuring only 0.4mm in thickness. Keeps original phone profile intact while safeguarding against scratches.",
            highlights = listOf("Semi-translucent matte finish", "Virtually zero added weight profiles", "Full camera lens zone closures"),
            imageUrls = listOf("https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),

        // === SMART WATCHES (5 Base) ===
        Product(
            id = "wea_1",
            name = "boAt Wave Prime Smartwatch",
            regularPrice = 2999.0,
            salePrice = 1299.0,
            stockQuantity = 85,
            categoryId = "wearables",
            brandName = "boAt",
            shortDesc = "AMOLED square dial with clear Bluetooth Call speaker.",
            description = "Premium lifestyle fitness interface. Outfitted with high speaker amplification to let you take calls instantly from the wrist interface.",
            highlights = listOf("1.83 inch high contrast touch screen", "Snug real-time Heart & SpO2 health tracking", "10 Days lasting battery performance"),
            imageUrls = listOf("https://images.unsplash.com/photo-1542496658-e33a6d0d50f6?auto=format&fit=crop&q=80&w=400"),
            specs = listOf(Specification("Display", "Resolution", "240x286 px"), Specification("General", "Waterproof", "IP68 Certification")),
            variants = emptyList(),
            reviews = listOf(Review("rev_wea_1", "Hardik K.", 4, "Value for money", "Best calling watch for under 1500 rupees.", "2026-06-05")),
            isFeatured = true,
            isBestSeller = true
        ),
        Product(
            id = "wea_2",
            name = "Ambrane FitBand HeartRate Sport Tracker",
            regularPrice = 1999.0,
            salePrice = 899.0,
            stockQuantity = 120,
            categoryId = "wearables",
            brandName = "Ambrane",
            shortDesc = "Lightweight track band with auto calories count.",
            description = "The ultimate gym partner. Measures daily exercise, walking counts, calorie burning graphs, and push incoming notification vibrating buzz.",
            highlights = listOf("Slim vertical fitness display", "Auto workout tracking engine", "Direct USB plug-and-charge body"),
            imageUrls = listOf("https://images.unsplash.com/photo-1508685096489-7aacd43bd3b1?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "wea_3",
            name = "Realme Watch S Slim Dynamic Touch",
            regularPrice = 3499.0,
            salePrice = 1499.0,
            stockQuantity = 50,
            categoryId = "wearables",
            brandName = "Realme",
            shortDesc = "Circular aluminum smart dial with multi fitness modes.",
            description = "Outstanding dynamic watch configured with classical look. Fits formal clothing, active tracking counts, and lets you read messages easily.",
            highlights = listOf("Brilliant round shape design screen", "Aircraft alloy metal framework", "Personal breathing coaching modules"),
            imageUrls = listOf("https://images.unsplash.com/photo-1508685096489-7aacd43bd3b1?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList(),
            isNewArrival = true
        ),
        Product(
            id = "wea_4",
            name = "Spigen Rugged Armor Pro Watch Strap",
            regularPrice = 999.0,
            salePrice = 599.0,
            stockQuantity = 110,
            categoryId = "wearables",
            brandName = "Spigen",
            shortDesc = "Heavy robust protection band case for smartwatches.",
            description = "Transform your smartwatch into an indestructible tactical compass layout. Safeguards watch screen sides from high wall impacts.",
            highlights = listOf("Heavy shockproof watch casing", "Highly comfortable sweatproof silicone", "Precision tactile button cuts design"),
            imageUrls = listOf("https://images.unsplash.com/photo-1542496658-e33a6d0d50f6?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "wea_5",
            name = "Classic Genuine Leather Replacement Strap",
            regularPrice = 699.0,
            salePrice = 349.0,
            stockQuantity = 220,
            categoryId = "wearables",
            brandName = "Generic",
            shortDesc = "Durable leather strap with silver metallic buckle.",
            description = "Swap watch bands under 10 seconds. Made with supple authentic cowhide that builds a beautiful darker glow vintage character over time.",
            highlights = listOf("Quick-release spring structural pins", "22mm standard layout width", "Solid rustproof silver steel buckles"),
            imageUrls = listOf("https://images.unsplash.com/photo-1542496658-e33a6d0d50f6?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),

        // === AUDIO ACCESSORIES (5 Base) ===
        Product(
            id = "aud_1",
            name = "boAt Rockerz 255 Wireless Neckband",
            regularPrice = 1999.0,
            salePrice = 999.0,
            stockQuantity = 140,
            categoryId = "audio",
            brandName = "boAt",
            shortDesc = "High amplitude magnetic bass neckband earphones.",
            description = "India's highest selling wireless neckband. Excellent deep stereo sound pairing, long lasting battery, and durable wire neck support.",
            highlights = listOf("Super deep boAt signature bass drivers", "40 hours non-stop audio fuel", "Magnetic lock safety earbud tips"),
            imageUrls = listOf("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&q=80&w=400"),
            specs = listOf(Specification("Acoustic", "Driver Size", "10mm Dynamic"), Specification("General", "Charging Type", "Type-C Fast Charge")),
            variants = emptyList(),
            reviews = listOf(Review("rev_aud_1", "Sanjay G.", 5, "Amazing bass", "Best neckband ever, charging is very quick.", "2026-06-14")),
            isFeatured = true,
            isBestSeller = true
        ),
        Product(
            id = "aud_2",
            name = "Realme Buds 2 Wired In-Ear Earphones",
            regularPrice = 799.0,
            salePrice = 399.0,
            stockQuantity = 300,
            categoryId = "audio",
            brandName = "Realme",
            shortDesc = "Tangle-free braided wired earphones with Mic.",
            description = "Enjoy distortion-free analogue audio currents. 11.2mm moving coil drivers generate high vocal clarity and powerful ground thump.",
            highlights = listOf("11.2mm dynamic bass boost driver", "Tough braided cable structural cores", "Built-in 3 button active remote control"),
            imageUrls = listOf("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "aud_3",
            name = "OnePlus Bullets Wireless Z2 Bluetooth Bass",
            regularPrice = 2299.0,
            salePrice = 1499.0,
            stockQuantity = 80,
            categoryId = "audio",
            brandName = "OnePlus",
            shortDesc = "Warp Charge enabled premium audio neckband.",
            description = "Incredible spatial surround sound from OnePlus. A rapid 10-minutes warp charge injects a whopping 20-hours of high fidelity musical experience.",
            highlights = listOf("12.4mm massive sound bass drivers", "Incredible 30 Hours active playback", "IP55 sweat and water resistance rating"),
            imageUrls = listOf("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList(),
            isNewArrival = true
        ),
        Product(
            id = "aud_4",
            name = "Mi Active Dual Driver Earphones",
            regularPrice = 999.0,
            salePrice = 499.0,
            stockQuantity = 190,
            categoryId = "audio",
            brandName = "Mi",
            shortDesc = "Premium auxiliary earphones with dual internal subwoofers.",
            description = "Rich precise frequencies divided safely between specialized high frequency tweeter and a separate deep sub-woofer dynamic driver.",
            highlights = listOf("Dual drivers in each ear piece", "Premium braided outer cord", "Magnetic storage secure attachments"),
            imageUrls = listOf("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        ),
        Product(
            id = "aud_5",
            name = "Spigen AirPods Armor Case Schutz",
            regularPrice = 499.0,
            salePrice = 249.0,
            stockQuantity = 140,
            categoryId = "audio",
            brandName = "Spigen",
            shortDesc = "Robust secure case wrapper for Apple TWS boxes.",
            description = "Ensure clean pristine look of your Earbuds charge box. Fits comfortably, repels drop impacts and contains dynamic metal hook hanger.",
            highlights = listOf("Snug silicone shock absorbent frame", "Includes secure metal carabiner clip", "Supports pass-through wireless induction charge"),
            imageUrls = listOf("https://images.unsplash.com/photo-1590658268037-6bf12165a8df?auto=format&fit=crop&q=80&w=400"),
            specs = emptyList(),
            variants = emptyList(),
            reviews = emptyList()
        )
    )

    val products: List<Product> = buildList {
        // Distinct images with beautiful, colorful electronic accessories representing corresponding categories
        val cablesImagesList = listOf(
            "https://images.unsplash.com/photo-1541660724482-622c21417f54?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1588508065123-287b28e013da?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1611532736597-92e9e16f7f52?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1558244661-d248897f7bc4?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1608156639585-b3a032ef9689?auto=format&fit=crop&q=80&w=400"
        )
        val chargersImagesList = listOf(
            "https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1622445262465-2481c4574875?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1629131726617-438920a67272?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1619191168246-130f0254426c?auto=format&fit=crop&q=80&w=400"
        )
        val coversImagesList = listOf(
            "https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1586953208448-b95a79798f07?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1625412447414-399e2a873b22?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1615822384976-1349f7e52003?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1541807084-5c52b6b3adef?auto=format&fit=crop&q=80&w=400"
        )
        val wearablesImagesList = listOf(
            "https://images.unsplash.com/photo-1542496658-e33a6d0d50f6?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1508685096489-7aacd43bd3b1?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1434494878577-86c23bcb06b9?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1517502884422-41eaaced0168?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1539874754764-5a96559165b0?auto=format&fit=crop&q=80&w=400"
        )
        val audioImagesList = listOf(
            "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1590658268037-6bf12165a8df?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1583394838336-acd977736f90?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1487215078519-e21cc028cb29?auto=format&fit=crop&q=80&w=400",
            "https://images.unsplash.com/photo-1484704849700-f032a568e944?auto=format&fit=crop&q=80&w=400"
        )

        // Add all handcrafted base products with programmatic unique images
        val uniqueBaseProducts = baseProducts.map { baseProduct ->
            val imgList = when (baseProduct.categoryId) {
                "cables" -> cablesImagesList
                "chargers" -> chargersImagesList
                "covers" -> coversImagesList
                "wearables" -> wearablesImagesList
                "audio" -> audioImagesList
                else -> emptyList()
            }
            if (imgList.isNotEmpty()) {
                val idNum = baseProduct.id.filter { it.isDigit() }.toIntOrNull() ?: 1
                val imgIndex = (idNum - 1).coerceIn(0, imgList.size - 1)
                // Append a unique target seed to prevent image asset recycling
                val finalUrl = if (imgList[imgIndex].contains("?")) {
                    "${imgList[imgIndex]}&seed=${baseProduct.id}"
                } else {
                    "${imgList[imgIndex]}?seed=${baseProduct.id}"
                }
                baseProduct.copy(imageUrls = listOf(finalUrl))
            } else {
                baseProduct
            }
        }
        addAll(uniqueBaseProducts)

        // Let's generate extra products to ensure there are exactly 20 products per category
        val categoriesList = listOf("cables", "chargers", "covers", "wearables", "audio")
        val brandsMap = mapOf(
            "cables" to listOf("boAt", "Spigen", "Ambrane", "Portronics", "Anker", "Belkin", "Mi"),
            "chargers" to listOf("Stuffcool", "Anker", "Mi", "Ambrane", "OnePlus", "Samsung", "Portronics"),
            "covers" to listOf("Spigen", "Ringke", "DailyObjects", "Unigen", "Realme", "Apple", "UAG"),
            "wearables" to listOf("boAt", "Ambrane", "Realme", "Noise", "Fire-Boltt", "Fastrack", "Boult"),
            "audio" to listOf("boAt", "Realme", "OnePlus", "Mi", "JBL", "Sony", "Sennheiser")
        )
        
        categoriesList.forEach { catId ->
            val existingCount = baseProducts.count { it.categoryId == catId }
            val brands = brandsMap[catId] ?: listOf("Generic")
            
            for (i in (existingCount + 1)..20) {
                val brand = brands[i % brands.size]
                val itemNoun = when (catId) {
                    "cables" -> listOf("Fast Charging Cable", "Super-Sync USB-C Cord", "OTG Connector Adapter", "Braided Aux Cable", "Spiral Cable Protector").random()
                    "chargers" -> listOf("Nano GaN Wall Adapter", "Dual-Port Smart Car Charger", "Wireless Charging Plate", "Speedy Extension Cord", "Portable Slim Powerbank").random()
                    "covers" -> listOf("Ultra Protective Silicon Shell", "Matte Shockproof TPU Cover", "Carbon Fiber Armor Case", "Magnetic Wallet Back Cover", "Premium Tempered Screen Guard").random()
                    "wearables" -> listOf("Active Life Smartwatch", "Fit Tracker Sport Band", "Genuine Leather replacement Strap", "Robust Metal Loop Strap", "Unisex Rugged Fitness Watch").random()
                    "audio" -> listOf("Extra Bass Wired Earphones", "Flexible Silicone Neckband", "Elite Protective AirPod Case", "Hi-Res Audio Jack Splitter", "Heavy-Bass Stereo Earplugs").random()
                    else -> "Accessory Pro"
                }
                
                val salePrice = (149..1499).random().toDouble()
                val regPrice = salePrice + (100..500).random().toDouble()
                val name = "$brand $itemNoun (Edition v$i)"
                
                val selectedImageBase = when (catId) {
                    "cables" -> cablesImagesList[i % cablesImagesList.size]
                    "chargers" -> chargersImagesList[i % chargersImagesList.size]
                    "covers" -> coversImagesList[i % coversImagesList.size]
                    "wearables" -> wearablesImagesList[i % wearablesImagesList.size]
                    "audio" -> audioImagesList[i % audioImagesList.size]
                    else -> "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?auto=format&fit=crop&q=80&w=400"
                }
                val selectedImage = if (selectedImageBase.contains("?")) {
                    "$selectedImageBase&seed=${catId}_gen_$i"
                } else {
                    "$selectedImageBase?seed=${catId}_gen_$i"
                }

                add(
                    Product(
                        id = "${catId.take(3)}_gen_$i",
                        name = name,
                        regularPrice = regPrice,
                        salePrice = salePrice,
                        stockQuantity = (20..200).random(),
                        categoryId = catId,
                        brandName = brand,
                        shortDesc = "Reliable $brand $itemNoun with active protection mechanics.",
                        description = "Experience durable utility with the $brand $itemNoun. Specially designed to support daily wear-and-tear while providing seamless compatibility with all modern mobile devices. Built-in security layers prevent overheating and electric load fluctuation.",
                        highlights = listOf(
                            "Ergonomic compact lightweight design",
                            "Premium $brand styling accents",
                            "Fully tested for safety compliance"
                        ),
                        imageUrls = listOf(selectedImage),
                        specs = listOf(
                            Specification("General", "Brand Name", brand),
                            Specification("Technical", "Category Classification", catId.uppercase()),
                            Specification("Guarantee", "Manufacturer Warranty", "6 Months Limited")
                        ),
                        variants = emptyList(),
                        reviews = emptyList(),
                        isFeatured = (i % 6 == 0),
                        isNewArrival = (i % 5 == 0),
                        isBestSeller = (i % 7 == 0)
                    )
                )
            }
        }
    }
}
