package com.example.jk01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataService
{
    private static DataService instance;
    private Manufacturer manufacturer;
    private List<NewsItem> newsList;
    private List<LaptopModel> laptopList;

    private DataService() {
        manufacturer = new Manufacturer(
                "ASUS",
                "Тайвань",
                "https://upload.wikimedia.org/wikipedia/commons/2/2e/ASUS_Logo.svg",
                14700,
                "ASUS — транснациональная компания, специализирующаяся на компьютерной электронике (материнские платы, видеокарты, ноутбуки, мобильные телефоны).",
                "Компания была основана в 1989 году в Тайбэе. Название происходит от слова Pegasus (Пегас) — символа вдохновения и творчества. ASUS начинала как небольшая фирма по производству материнских плат, а теперь является мировым лидером в IT-индустрии.",
                "https://www.asus.com/about-asus-history",
                Arrays.asList(
                        "https://ko.com.ua/files/u5101/jzrsm2ti.jpg",
                        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRlHICOKVKfxmCAI_gv7Kea0xH2atwJJKJr5A&s"
                )
        );

        newsList = new ArrayList<>();
        newsList.add(new NewsItem(1, "Анонс нового ZenBook", "Представлен невероятно тонкий ультрабук.",
                "Компания ASUS представила новый ZenBook с революционным OLED-экраном.",
                "https://dlcdnwebimgs.asus.com/gain/53d4a89d-7321-473b-bfc9-505466b60408/w800",
                Arrays.asList(
                        "https://dlcdnwebimgs.asus.com/gain/53d4a89d-7321-473b-bfc9-505466b60408/w800",
                        "https://dlcdnwebimgs.asus.com/gain/53d4a89d-7321-473b-bfc9-505466b60408/w800"
                )));
        newsList.add(new NewsItem(2, "Рекордная прибыль ROG", "Игровое подразделение бьет рекорды продаж.",
                "Подразделение Republic of Gamers (ROG) отчиталось о рекордной прибыли за квартал.",
                "https://s3.ap-southeast-1.amazonaws.com/images.asianage.com/images/aa-Cover-26rquaafst6h82ut0dkknts267-20190116184019.Medi.jpeg",
                Arrays.asList("https://s3.ap-southeast-1.amazonaws.com/images.asianage.com/images/aa-Cover-26rquaafst6h82ut0dkknts267-20190116184019.Medi.jpeg")));

        laptopList = new ArrayList<>();
        laptopList.add(new LaptopModel(1, "ZenBook 14", "Стильный ультрабук для работы",
                "Процессор: Intel Core i7, ОЗУ: 16 ГБ, SSD: 1 ТБ, Экран: 14 дюймов OLED 90Гц. Вес: 1.1 кг.",
                "https://dlcdnwebimgs.asus.com/gain/8051bbcf-7796-40a1-8f94-9fe94cd55454/",
                Arrays.asList(
                        "https://dlcdnwebimgs.asus.com/gain/8051bbcf-7796-40a1-8f94-9fe94cd55454/",
                        "https://dlcdnwebimgs.asus.com/gain/8051bbcf-7796-40a1-8f94-9fe94cd55454/"
                )));
        laptopList.add(new LaptopModel(2, "ROG Strix SCAR", "Мощнейший игровой ноутбук",
                "Процессор: Intel Core i9, Видеокарта: NVIDIA RTX 4080, ОЗУ: 32 ГБ, Экран: 17 дюймов 240Гц.",
                "https://media.power-cdn.net/images/h-f0f9ceabd9506f7f2450436d7790a5d5/products/3012612/3012612_1_600x600_t_g.webp",
                Arrays.asList(
                        "https://media.power-cdn.net/images/h-f0f9ceabd9506f7f2450436d7790a5d5/products/3012612/3012612_1_600x600_t_g.webp"
                )));
    }

    public static synchronized DataService getInstance()
    {
        if (instance == null) instance = new DataService();
        return instance;
    }

    public Manufacturer getManufacturer() { return manufacturer; }
    public List<NewsItem> getNewsList() { return newsList; }
    public List<LaptopModel> getLaptopList() { return laptopList; }

    public NewsItem getNewsById(int id)
    {
        return newsList.stream().filter(n -> n.getId() == id).findFirst().orElse(null);
    }

    public LaptopModel getLaptopById(int id)
    {
        return laptopList.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }
}
