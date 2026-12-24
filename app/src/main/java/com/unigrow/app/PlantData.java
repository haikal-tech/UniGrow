package com.unigrow.app;

import androidx.annotation.DrawableRes;

/** Data tanaman dan langkah panduan. Semua disimpan dalam app (offline). */
public class PlantData {

    public static class Step {
        public final String title, emoji, tip;
        @DrawableRes public final int imageResId;
        public final String[] items;

        Step(String title, String emoji, String tip, String... items) {
            this(title, emoji, tip, 0, items);
        }

        Step(String title, String emoji, String tip, @DrawableRes int imageResId, String... items) {
            this.title = title;
            this.emoji = emoji;
            this.tip = tip;
            this.imageResId = imageResId;
            this.items = items;
        }
    }

    public static class Plant {
        public final String id, name, emoji, level;
        @DrawableRes public final int imageResId;
        public final Step[] steps;

        Plant(String id, String name, String emoji, String level, @DrawableRes int imageResId, Step... steps) {
            this.id = id;
            this.name = name;
            this.emoji = emoji;
            this.level = level;
            this.imageResId = imageResId;
            this.steps = steps;
        }
    }

    public static final Plant[] ALL = {

            new Plant("terung", "Terung", "🍆", "Sederhana", R.drawable.gambarterung,
                    new Step("Sediakan bekas dan tanah", "🪣",
                            "Lubang saliran penting supaya akar tidak busuk.",
                            R.drawable.bekaskomposisitanah,
                            "Bekas dalam 30 cm dengan lubang saliran",
                            "Tanah kebun + kompos (2:1)",
                            "Letak di tempat cerah 6 jam sehari"),
                    new Step("Semai biji benih", "🌰",
                            "Biji bercambah dalam 7 hingga 10 hari.",
                            R.drawable.tanam_benih,
                            "Rendam biji 6 jam",
                            "Tanam 1 cm dalam dan tutup nipis",
                            "Siram dengan semburan halus"),
                    new Step("Jaga anak benih", "🌱",
                            "Tanah hendaklah lembap, bukan bergenang.",
                            R.drawable.menyiram,
                            "Siram pagi setiap hari",
                            "Lindung daripada hujan lebat",
                            "Tunggu sehingga 3 helai daun"),
                    new Step("Pindah ke bekas besar", "🪴",
                            "Pegang daun, bukan batang yang lembut.",
                            R.drawable.pemindahanpokok,
                            "Pilih anak pokok paling sihat",
                            "Pindah semasa petang",
                            "Siram selepas pindah"),
                    new Step("Baja dan siram", "💧",
                            "Jangan letak baja terlalu dekat dengan batang.",
                            R.drawable.menyiram,
                            "Baja NPK setiap 2 minggu",
                            "Siram pagi dan petang",
                            "Pasang kayu penyokong"),
                    new Step("Kawalan perosak", "🐛",
                            "Mulakan kawalan sebaik sahaja nampak tanda pertama.",
                            R.drawable.meracun,
                            "Periksa bawah daun setiap hari",
                            "Buang ulat dengan tangan",
                            "Semburan air sabun jika perlu"),
                    new Step("Tuai hasil", "🍆",
                            "Tuaian kerap menggalakkan buah baharu.",
                            R.drawable.terungdituai,
                            "Tuai bila kulit berkilat",
                            "Guna gunting, jangan tarik",
                            "Tuai setiap 3 hingga 4 hari")),

            new Plant("tomato", "Tomato", "🍅", "Sederhana", R.drawable.gambartomato,
                    new Step("Sediakan bekas dan tanah", "🪣",
                            "Tomato suka matahari penuh.",
                            R.drawable.bekaskomposisitanah,
                            "Bekas dalam 30 cm",
                            "Tanah gembur + kompos",
                            "Tempat cerah 6 hingga 8 jam"),
                    new Step("Semai biji benih", "🌰",
                            "Biji bercambah dalam 5 hingga 7 hari.",
                            R.drawable.tanam_benih,
                            "Tanam 0.5 cm dalam",
                            "Siram halus",
                            "Letak di tempat teduh separa"),
                    new Step("Jaga anak benih", "🌱",
                            "Pastikan angin cukup untuk batang yang kuat.",
                            R.drawable.menyiram,
                            "Siram setiap pagi",
                            "Tunggu 2 hingga 3 helai daun",
                            "Buang yang lemah"),
                    new Step("Pindah dan pasang tiang", "🪴",
                            "Tanam dalam supaya akar tumbuh di sepanjang batang.",
                            R.drawable.batangtomato,
                            "Pindah ke bekas tetap",
                            "Tanam sedalam daun pertama",
                            "Pasang tiang atau tali"),
                    new Step("Baja dan siram", "💧",
                            "Daun basah mudah dijangkiti kulat.",
                            R.drawable.menyiram,
                            "Baja setiap 2 minggu",
                            "Siram di pangkal, bukan daun",
                            "Ikat batang pada tiang"),
                    new Step("Buang tunas sisi", "✂️",
                            "Tunas dibuang supaya tenaga ke buah.",
                            R.drawable.meracun,
                            "Cari tunas di celah daun",
                            "Pintal atau gunting tunas kecil",
                            "Buang daun kuning"),
                    new Step("Tuai hasil", "🍅",
                            "Buah masak lebih manis jika dibiarkan di pokok.",
                            R.drawable.gambartomato,
                            "Tuai bila merah sekata",
                            "Petik bersama tangkai",
                            "Simpan pada suhu bilik")),

            new Plant("sawi", "Sawi", "🥬", "Mudah", R.drawable.gambarsawi,
                    new Step("Sediakan bekas dan tanah", "🪣",
                            "Sawi tumbuh pantas, sesuai untuk pemula.",
                            R.drawable.bekaskomposisitanah,
                            "Bekas cetek 15 cm",
                            "Tanah gembur + kompos",
                            "Tempat cerah separa teduh"),
                    new Step("Tabur biji benih", "🌰",
                            "Biji bercambah dalam 3 hingga 4 hari.",
                            R.drawable.tanam_benih,
                            "Tabur nipis di permukaan",
                            "Tutup dengan tanah 0.5 cm",
                            "Siram halus"),
                    new Step("Siram dan jarangkan", "💧",
                            "Pokok yang rapat tumbuh kecil dan kurus.",
                            R.drawable.menyiram,
                            "Siram pagi dan petang",
                            "Jarangkan anak pokok 10 cm",
                            "Baja organik setiap minggu"),
                    new Step("Tuai hasil", "🥬",
                            "Tuai pagi hari untuk daun yang segar.",
                            R.drawable.sawidituai,
                            "Tuai selepas 25 hingga 30 hari",
                            "Potong pada pangkal",
                            "Basuh sebelum makan")),

            new Plant("cili", "Cili", "🌶️", "Sederhana", R.drawable.gambarpokokcili,
                    new Step("Sediakan bekas dan tanah", "🪣",
                            "Campuran sekam menjadikan tanah lebih gembur.",
                            R.drawable.bekaskomposisitanah,
                            "Bekas dalam 25 cm dengan lubang saliran",
                            "Tanah 2 : kompos 1 : sekam 1",
                            "Letak di tempat cerah"),
                    new Step("Tanam biji benih", "🌰",
                            "Biji cili bercambah dalam 7 hingga 14 hari. Bersabar.",
                            R.drawable.tanam_benih,
                            "Rendam biji 6 jam",
                            "Tanam 0.5 cm dalam",
                            "Siram halus setiap pagi"),
                    new Step("Jaga anak benih", "🌱",
                            "Jangan siram terlalu banyak. Tanah lembap sudah cukup.",
                            R.drawable.menyiram,
                            "Pastikan tanah sentiasa lembap",
                            "Letak di cahaya pagi",
                            "Tunggu sehingga 4 helai daun"),
                    new Step("Pilih dan pindah pokok", "🪴",
                            "Pindah semasa petang untuk elak layu.",
                            R.drawable.gambarpokokcili,
                            "Pilih anak pokok paling sihat",
                            "Pindah ke bekas tetap",
                            "Siram selepas pindah"),
                    new Step("Siram dan baja pokok", "💧",
                            "Jika daun layu, periksa air dahulu sebelum tambah baja.",
                            R.drawable.menyiram,
                            "Siram setiap pagi",
                            "Baja NPK setiap 2 minggu",
                            "Buang daun kuning"),
                    new Step("Kawalan perosak", "🐛",
                            "Jangan petik buah hijau terlalu awal. Tunggu merah sepenuhnya.",
                            R.drawable.cilidituai,
                            "Periksa daun setiap hari",
                            "Buang kutu daun dengan semburan air sabun",
                            "Asingkan pokok yang dijangkiti")),

            new Plant("jagung", "Jagung", "🌽", "Sederhana", R.drawable.gambarjagung,
                    new Step("Sediakan bekas dan tanah", "🪣",
                            "Tanam 3 pokok sebekas untuk pendebungaan yang baik.",
                            R.drawable.bekaskomposisitanah,
                            "Bekas besar dalam 40 cm",
                            "Tanah subur + kompos",
                            "Tempat cerah sepenuhnya"),
                    new Step("Tanam biji benih", "🌰",
                            "Biji bercambah dalam 5 hingga 7 hari.",
                            R.drawable.tanam_benih,
                            "Tanam 3 cm dalam",
                            "Jarak 15 cm antara biji",
                            "Siram sehingga lembap"),
                    new Step("Jaga anak pokok", "🌱",
                            "Tanah di pangkal membantu batang tegak.",
                            R.drawable.menyiram,
                            "Siram setiap pagi",
                            "Jarangkan, kekalkan yang kuat",
                            "Tambah tanah di pangkal"),
                    new Step("Baja dan siram", "💧",
                            "Jagung perlukan banyak air ketika berbunga.",
                            R.drawable.gambarjagung,
                            "Baja nitrogen setiap 2 minggu",
                            "Siram dalam, 2 hingga 3 kali seminggu",
                            "Buang rumpai"),
                    new Step("Tuai hasil", "🌽",
                            "Jagung paling manis ketika baru dipetik.",
                            R.drawable.jagungdituai,
                            "Tuai bila rambut jagung kering",
                            "Pulas tongkol ke bawah",
                            "Masak dalam masa 1 hari"))
    };

    public static Plant find(String id) {
        if (id == null) return null;
        for (Plant p : ALL) {
            if (p.id.equals(id)) return p;
        }
        return null;
    }
}