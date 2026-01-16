<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use Illuminate\Support\Facades\DB;
use App\Models\Material;

class MaterialSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        // Clear existing materials to avoid duplicates
        DB::statement('SET FOREIGN_KEY_CHECKS=0;');
        Material::truncate();
        DB::statement('SET FOREIGN_KEY_CHECKS=1;');

        $materials = [
            // === HUKUM NUN MATI & TANWIN ===
            [
                'title' => 'Idgham Bighunnah',
                'category' => 'Hukum Nun',
                'description' => 'Idgham Bighunnah terjadi apabila Nun Sukun atau Tanwin bertemu dengan salah satu huruf: Ya, Nun, Mim, Wau. Cara membacanya dilebur dengan dengung.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example1',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Idgham Bilaghunnah',
                'category' => 'Hukum Nun',
                'description' => 'Idgham Bilaghunnah terjadi apabila Nun Sukun atau Tanwin bertemu dengan huruf Lam atau Ra. Cara membacanya dilebur tanpa dengung.',
                'type' => 'article',
                'url' => 'https://example.com/article/idgham-bilaghunnah',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Izhhar Halqi',
                'category' => 'Hukum Nun',
                'description' => 'Izhhar Halqi adalah apabila Nun Sukun atau Tanwin bertemu huruf halqi (Alif, Ha, Kha, Ain, Ghain, Ha). Dibaca jelas.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example2',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Iqlab',
                'category' => 'Hukum Nun',
                'description' => 'Iqlab terjadi jika Nun Sukun atau Tanwin bertemu huruf Ba. Suara Nun diganti menjadi Mim samar.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example3',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Ikhfa Haqiqi',
                'category' => 'Hukum Nun',
                'description' => 'Ikhfa Haqiqi adalah menyamarkan bunyi Nun Sukun atau Tanwin ketika bertemu dengan 15 huruf Ikhfa.',
                'type' => 'article',
                'url' => 'https://example.com/article/ikhfa',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],

            // === HUKUM MIM MATI ===
            [
                'title' => 'Ikhfa Syafawi',
                'category' => 'Hukum Mim',
                'description' => 'Ikhfa Syafawi terjadi apabila Mim Mati bertemu dengan huruf Ba. Dibaca samar dengan dengung.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example4',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Idgham Mimi (Mitslain)',
                'category' => 'Hukum Mim',
                'description' => 'Idgham Mimi terjadi apabila Mim Mati bertemu dengan huruf Mim. Dibaca melebur dengan dengung.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example5',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Izhhar Syafawi',
                'category' => 'Hukum Mim',
                'description' => 'Izhhar Syafawi adalah apabila Mim Mati bertemu huruf selain Mim dan Ba. Dibaca jelas di bibir.',
                'type' => 'article',
                'url' => 'https://example.com/article/izhhar-syafawi',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],

            // === MAD ===
            [
                'title' => 'Mad Thabi\'i',
                'category' => 'Mad',
                'description' => 'Mad asli yang dibaca panjang 2 harakat apabila ada Alif setelah Fathah, Ya Sukun setelah Kasrah, atau Wau Sukun setelah Dhammah.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example6',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Mad Wajib Muttashil',
                'category' => 'Mad',
                'description' => 'Mad Thabi\'i bertemu Hamzah dalam satu kata. Dibaca panjang 4-5 harakat.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example7',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Mad Jaiz Munfashil',
                'category' => 'Mad',
                'description' => 'Mad Thabi\'i bertemu Hamzah di lain kata. Dibaca panjang 2, 4, atau 5 harakat.',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example8',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],

            // === MAKHRAJ ===
            [
                'title' => 'Makhraj Al-Jauf',
                'category' => 'Makhraj',
                'description' => 'Tempat keluar huruf dari rongga mulut dan tenggorokan (Huruf Mad).',
                'type' => 'article',
                'url' => 'https://example.com/article/makhraj-jauf',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Makhraj Al-Halq',
                'category' => 'Makhraj',
                'description' => 'Tempat keluar huruf dari tenggorokan (Hamzah, Ha, Ain, Ha, Ghain, Kha).',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example9',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],

            // === SIFAT ===
            [
                'title' => 'Sifat Hams',
                'category' => 'Sifat',
                'description' => 'Mengalirnya nafas ketika mengucapkan huruf (Fahatsahu Syakhshun Sakat).',
                'type' => 'article',
                'url' => 'https://example.com/article/sifat-hams',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
            [
                'title' => 'Sifat Qalqalah',
                'category' => 'Sifat',
                'description' => 'Memantulnya suara ketika huruf sukun (Baju Di Toko).',
                'type' => 'video',
                'url' => 'https://www.youtube.com/watch?v=example10',
                'thumbnail_url' => 'https://images.unsplash.com/photo-1542816417-0983c9c9ad53?auto=format&fit=crop&q=80&w=300&h=200',
            ],
        ];

        foreach ($materials as $material) {
            Material::create($material);
        }
    }
}
