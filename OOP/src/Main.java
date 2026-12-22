public class Main {
    public static void main(String[] args) {
        Announcement announcement = new Announcement(
                "/image1",
                28800.00,
                "+994554443322",
                "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since 1966,",
                "Vasif",
                "22.12.2026",
                "Gence",
                false,
                false,
                false,
                "BMW",
                "430",
                "2.0 L",
                "Benzin",
                2015,
                "Ag",
                172000,
                "Arxa",
                false,
                5,
                "Vurugu yoxdur, renglenmeyib",
                "Amerika",
                true
                );

        Announcement announcement2 = new Announcement(
                "/image2",
                34500.00,
                "+994507654321",
                "Avtomobil ideal vəziyyətdədir. Bütün texniki baxımları vaxtında olunub.",
                "Elvin",
                "22.12.2026",
                "Bakı",
                true,
                false,
                true,
                "Mercedes-Benz",
                "C 300",
                "2.0 L",
                "Benzin",
                2018,
                "Qara",
                124000,
                "Arxa",
                false,
                5,
                "Vuruğu yoxdur, rənglənməyib",
                "Almaniya",
                true
        );

        Announcement announcement3 = new Announcement(
                "/image3",
                42700.00,
                "+994557823456",
                "Avtomobil əla vəziyyətdədir. Heç bir əlavə xərc tələb etmir.",
                "Murad",
                "22.12.2026",
                "Sumqayıt",
                true,
                true,
                false,
                "Audi",
                "A6",
                "3.0 L",
                "Dizel",
                2019,
                "Boz",
                98500,
                "Tam",
                false,
                5,
                "Vuruğu yoxdur, rənglənməyib",
                "Almaniya",
                true
        );

        System.out.println(announcement);
        System.out.println(announcement2);
        System.out.println(announcement3);
    }
}