package kotlin_in_action.section_12_annotations_and_reflections.annotations;

public class AnnotationTargetsTest {
    public static void main(String[] args) {
        Goods goods = new Goods("Coffee", 30);

        // getter властивості name: звичайний getName()
        System.out.println(goods.getName());

        // price: getter і setter стандартні, @set:Deprecated у Java дає позначку @Deprecated на setPrice
        System.out.println(goods.getPrice());
        goods.setPrice(40);

        // @get:JvmName("isExpensive"): геттер називається isExpensive(), а не getExpensive()
        System.out.println(goods.isExpensive());

        // extension-функція: receiver стає першим параметром, клас названий через @file:JvmName
        System.out.println(GoodsHelpers.blackFridayPrice(goods));

        // звичайна функція верхнього рівня
        System.out.println(GoodsHelpers.formatPrice(goods.getPrice()));
    }
}
