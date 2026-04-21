package com.talabaty.app.data;

import com.talabaty.app.R;
import com.talabaty.app.models.Category;
import com.talabaty.app.models.MenuItem;
import com.talabaty.app.models.Restaurant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SampleData {

    public static List<Category> categories() {
        return Arrays.asList(
                new Category("برجر", "🍔", R.drawable.bg_food_orange),
                new Category("بيتزا", "🍕", R.drawable.bg_food_yellow),
                new Category("شاورما", "🌯", R.drawable.bg_food_pink),
                new Category("سوشي", "🍣", R.drawable.bg_food_lime),
                new Category("حلويات", "🍰", R.drawable.bg_food_purple),
                new Category("قهوة", "☕", R.drawable.bg_food_orange),
                new Category("صحي", "🥗", R.drawable.bg_food_lime)
        );
    }

    public static List<Restaurant> restaurants() {
        List<Restaurant> list = new ArrayList<>();

        list.add(new Restaurant(
                "برجر هاوس", "ألذ برجر بالحارة", "🍔", 4.8, 25, 1.2, true,
                R.drawable.bg_food_orange,
                Arrays.asList(
                        new MenuItem("تشيز برجر مزدوج", "قطعتين لحم، جبنة شيدر، صوص خاص", "🍔", 75000, R.drawable.bg_food_orange),
                        new MenuItem("برجر دجاج كرنشي", "دجاج مقرمش مع مايونيز ثوم", "🍗", 65000, R.drawable.bg_food_yellow),
                        new MenuItem("بطاطا ودجز", "بطاطا حارة بنكهة الباربكيو", "🍟", 35000, R.drawable.bg_food_pink),
                        new MenuItem("ميلك شيك فراولة", "كريمي وبارد، بنّو خيالي", "🥤", 40000, R.drawable.bg_food_pink)
                )
        ));

        list.add(new Restaurant(
                "بيتزا تايم", "إيطالي أصلي بطعم ع كيفك", "🍕", 4.6, 30, 2.1, false,
                R.drawable.bg_food_yellow,
                Arrays.asList(
                        new MenuItem("بيتزا مارغريتا", "موزاريلا، بندورة، ريحان طازج", "🍕", 95000, R.drawable.bg_food_yellow),
                        new MenuItem("بيتزا بيبروني", "بيبروني، جبنة موزاريلا، أوريغانو", "🍕", 110000, R.drawable.bg_food_orange),
                        new MenuItem("غارلك بريد", "خبز محمّص بزبدة الثوم", "🥖", 40000, R.drawable.bg_food_lime)
                )
        ));

        list.add(new Restaurant(
                "ملك الشاورما", "شاورما عربي ع الأصول", "🌯", 4.9, 20, 0.8, true,
                R.drawable.bg_food_pink,
                Arrays.asList(
                        new MenuItem("شاورما دجاج", "دجاج متبّل، ثومية، خيار مخلل", "🌯", 45000, R.drawable.bg_food_pink),
                        new MenuItem("شاورما لحم", "لحم متبّل بالبهارات الشامية", "🌯", 55000, R.drawable.bg_food_orange),
                        new MenuItem("صحن مشاوي مشكّل", "كباب، شيش طاووق، كفتة", "🍢", 150000, R.drawable.bg_food_yellow)
                )
        ));

        list.add(new Restaurant(
                "سوشي رول", "ياباني فريش يومياً", "🍣", 4.7, 35, 3.4, false,
                R.drawable.bg_food_lime,
                Arrays.asList(
                        new MenuItem("كاليفورنيا رول", "8 قطع، أفوكادو وسرطان البحر", "🍣", 85000, R.drawable.bg_food_lime),
                        new MenuItem("سالمون نيغيري", "6 قطع سالمون طازج", "🍣", 110000, R.drawable.bg_food_pink),
                        new MenuItem("ميسو سوب", "حساء ياباني تقليدي", "🍲", 30000, R.drawable.bg_food_orange)
                )
        ));

        list.add(new Restaurant(
                "حلو ع بالي", "حلويات تجنّن جيل الزد", "🍰", 4.9, 20, 1.5, true,
                R.drawable.bg_food_purple,
                Arrays.asList(
                        new MenuItem("تشيز كيك فراولة", "قطعة فاخرة بصوص الفراولة", "🍰", 55000, R.drawable.bg_food_pink),
                        new MenuItem("براوني شوكولا", "براوني ساخن مع آيس كريم", "🍫", 50000, R.drawable.bg_food_purple),
                        new MenuItem("دونات سبرنكلز", "3 حبات بألوان قوس قزح", "🍩", 35000, R.drawable.bg_food_yellow)
                )
        ));

        list.add(new Restaurant(
                "قهوتي", "ثيرد ويف كوفي بقلب المدينة", "☕", 4.8, 15, 0.6, true,
                R.drawable.bg_food_orange,
                Arrays.asList(
                        new MenuItem("لاتيه آيس", "مع شراب الفانيلا", "🧋", 45000, R.drawable.bg_food_yellow),
                        new MenuItem("ماتشا لاتيه", "ماتشا ياباني فاخر", "🍵", 55000, R.drawable.bg_food_lime),
                        new MenuItem("كرواسون شوكولا", "زبدة فرنسية أصلية", "🥐", 30000, R.drawable.bg_food_orange)
                )
        ));

        return list;
    }
}
