package com.foodapp.config;

import com.foodapp.entity.*;
import com.foodapp.repository.FoodRepository;
import com.foodapp.repository.RestaurantRepository;
import com.foodapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;
    private final FoodRepository foodRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RestaurantRepository restaurantRepository, FoodRepository foodRepository,
                           UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.restaurantRepository = restaurantRepository;
        this.foodRepository = foodRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedAdmin();
        if (restaurantRepository.count() > 0) return;
        seedRestaurantsAndFoods();
    }

    private void seedAdmin() {
        if (userRepository.findByEmail("admin@foodapp.com").isEmpty()) {
            userRepository.save(User.builder()
                    .name("Admin").email("admin@foodapp.com")
                    .password(passwordEncoder.encode("admin123"))
                    .phone("9999999999").role(Role.ADMIN).build());
        }
    }

    private Food food(Restaurant r, String name, String desc, double price, String cat) {
        return Food.builder().restaurant(r).name(name).description(desc).price(price).category(cat).available(true).build();
    }

    private Restaurant restaurant(String name, String address, double rating, double lat, double lng) {
        return restaurantRepository.save(Restaurant.builder()
                .name(name).address(address).rating(rating).latitude(lat).longitude(lng).build());
    }

    private void seedRestaurantsAndFoods() {
        // 1. Domino's - MG Road
        Restaurant r1 = restaurant("Domino's Pizza", "MG Road, Bengaluru", 4.6, 12.9756, 77.6097);
        foodRepository.save(food(r1, "Margherita Pizza", "Classic cheese pizza", 249.0, "Veg"));
        foodRepository.save(food(r1, "Peppy Paneer Pizza", "Paneer with capsicum & onion", 299.0, "Veg"));
        foodRepository.save(food(r1, "Chicken Dominator", "Loaded chicken pizza", 399.0, "Non-Veg"));
        foodRepository.save(food(r1, "Garlic Bread", "Crispy garlic bread sticks", 99.0, "Veg"));

        // 2. KFC - Brigade Road
        Restaurant r2 = restaurant("KFC", "Brigade Road, Bengaluru", 4.4, 12.9719, 77.6074);
        foodRepository.save(food(r2, "Chicken Bucket (8 pcs)", "Crispy fried chicken", 599.0, "Non-Veg"));
        foodRepository.save(food(r2, "Zinger Burger", "Spicy chicken burger", 199.0, "Non-Veg"));
        foodRepository.save(food(r2, "Popcorn Chicken", "Bite-sized crispy chicken", 149.0, "Non-Veg"));
        foodRepository.save(food(r2, "Veg Strips", "Crispy veg strips", 129.0, "Veg"));

        // 3. Burger King - Koramangala
        Restaurant r3 = restaurant("Burger King", "Koramangala, Bengaluru", 4.2, 12.9352, 77.6245);
        foodRepository.save(food(r3, "Whopper", "Flame-grilled beef burger", 249.0, "Non-Veg"));
        foodRepository.save(food(r3, "Veg Whopper", "Flame-grilled veg patty", 199.0, "Veg"));
        foodRepository.save(food(r3, "Crispy Chicken Burger", "Crunchy chicken fillet", 179.0, "Non-Veg"));
        foodRepository.save(food(r3, "French Fries", "Golden crispy fries", 89.0, "Veg"));

        // 4. Pizza Hut - Indiranagar
        Restaurant r4 = restaurant("Pizza Hut", "Indiranagar, Bengaluru", 4.3, 12.9784, 77.6408);
        foodRepository.save(food(r4, "Farm House Pizza", "Loaded veggie pizza", 349.0, "Veg"));
        foodRepository.save(food(r4, "Chicken Supreme", "Chicken with veggies", 399.0, "Non-Veg"));
        foodRepository.save(food(r4, "Stuffed Garlic Bread", "Cheese stuffed garlic bread", 149.0, "Veg"));
        foodRepository.save(food(r4, "Pasta Arrabiata", "Spicy tomato pasta", 199.0, "Veg"));

        // 5. MTR - Lalbagh Road
        Restaurant r5 = restaurant("MTR - Mavalli Tiffin Room", "Lalbagh Road, Bengaluru", 4.8, 12.9507, 77.5848);
        foodRepository.save(food(r5, "Masala Dosa", "Crispy dosa with spiced potato filling", 80.0, "Veg"));
        foodRepository.save(food(r5, "Rava Idli", "Soft semolina idli with chutney", 70.0, "Veg"));
        foodRepository.save(food(r5, "Filter Coffee", "Traditional South Indian filter coffee", 30.0, "Veg"));
        foodRepository.save(food(r5, "Kesari Bath", "Sweet semolina dessert", 60.0, "Veg"));

        // 6. Vidyarthi Bhavan - Basavanagudi
        Restaurant r6 = restaurant("Vidyarthi Bhavan", "Gandhi Bazaar, Basavanagudi, Bengaluru", 4.7, 12.9422, 77.5731);
        foodRepository.save(food(r6, "Benne Masala Dosa", "Butter masala dosa", 90.0, "Veg"));
        foodRepository.save(food(r6, "Vada", "Crispy medu vada with sambar", 50.0, "Veg"));
        foodRepository.save(food(r6, "Idli Sambar", "Soft idlis with sambar & chutney", 60.0, "Veg"));
        foodRepository.save(food(r6, "Pongal", "Rice & lentil porridge with ghee", 70.0, "Veg"));

        // 7. Meghana Foods - Residency Road
        Restaurant r7 = restaurant("Meghana Foods", "Residency Road, Bengaluru", 4.6, 12.9716, 77.6013);
        foodRepository.save(food(r7, "Chicken Biryani", "Aromatic Andhra-style chicken biryani", 220.0, "Non-Veg"));
        foodRepository.save(food(r7, "Mutton Biryani", "Tender mutton biryani", 280.0, "Non-Veg"));
        foodRepository.save(food(r7, "Veg Biryani", "Fragrant vegetable biryani", 160.0, "Veg"));
        foodRepository.save(food(r7, "Raita", "Cooling yogurt with vegetables", 40.0, "Veg"));

        // 8. Empire Restaurant - Church Street
        Restaurant r8 = restaurant("Empire Restaurant", "Church Street, Bengaluru", 4.5, 12.9741, 77.6101);
        foodRepository.save(food(r8, "Chicken Shawarma", "Grilled chicken wrap", 120.0, "Non-Veg"));
        foodRepository.save(food(r8, "Mutton Kebab", "Juicy grilled mutton kebab", 180.0, "Non-Veg"));
        foodRepository.save(food(r8, "Paneer Tikka", "Grilled spiced paneer", 150.0, "Veg"));
        foodRepository.save(food(r8, "Chicken 65", "Spicy deep-fried chicken", 160.0, "Non-Veg"));

        // 9. Truffles - Koramangala 5th Block
        Restaurant r9 = restaurant("Truffles", "Koramangala 5th Block, Bengaluru", 4.5, 12.9341, 77.6268);
        foodRepository.save(food(r9, "Bacon Cheeseburger", "Juicy beef patty with bacon", 299.0, "Non-Veg"));
        foodRepository.save(food(r9, "Mushroom Swiss Burger", "Sautéed mushroom with Swiss cheese", 249.0, "Veg"));
        foodRepository.save(food(r9, "Truffle Fries", "Fries tossed in truffle oil", 149.0, "Veg"));
        foodRepository.save(food(r9, "Chocolate Lava Cake", "Warm chocolate cake with molten center", 179.0, "Veg"));

        // 10. Toit Brewpub - Indiranagar
        Restaurant r10 = restaurant("Toit Brewpub", "Indiranagar, Bengaluru", 4.4, 12.9792, 77.6380);
        foodRepository.save(food(r10, "Fish & Chips", "Beer-battered fish with fries", 349.0, "Non-Veg"));
        foodRepository.save(food(r10, "Nachos with Salsa", "Crispy nachos with fresh salsa", 199.0, "Veg"));
        foodRepository.save(food(r10, "BBQ Chicken Wings", "Smoky BBQ glazed wings", 299.0, "Non-Veg"));
        foodRepository.save(food(r10, "Margherita Pizza", "Wood-fired margherita", 299.0, "Veg"));

        // 11. Brahmin's Coffee Bar - Shankarapuram
        Restaurant r11 = restaurant("Brahmin's Coffee Bar", "Shankarapuram, Bengaluru", 4.6, 12.9469, 77.5712);
        foodRepository.save(food(r11, "Idli Vada", "Soft idli with crispy vada", 50.0, "Veg"));
        foodRepository.save(food(r11, "Khara Bath", "Spicy semolina upma", 40.0, "Veg"));
        foodRepository.save(food(r11, "Chow Chow Bath", "Sweet & spicy semolina combo", 55.0, "Veg"));
        foodRepository.save(food(r11, "Filter Coffee", "Strong South Indian coffee", 25.0, "Veg"));

        // 12. Koshy's - St. Mark's Road
        Restaurant r12 = restaurant("Koshy's", "St. Mark's Road, Bengaluru", 4.3, 12.9726, 77.6058);
        foodRepository.save(food(r12, "Chicken Stew", "Kerala-style chicken stew with appam", 220.0, "Non-Veg"));
        foodRepository.save(food(r12, "Prawn Curry", "Spicy coastal prawn curry", 280.0, "Non-Veg"));
        foodRepository.save(food(r12, "Veg Cutlet", "Crispy mixed vegetable cutlet", 120.0, "Veg"));
        foodRepository.save(food(r12, "Caramel Custard", "Classic baked caramel custard", 90.0, "Veg"));

        // 13. Nagarjuna - Residency Road
        Restaurant r13 = restaurant("Nagarjuna", "Residency Road, Bengaluru", 4.5, 12.9710, 77.6020);
        foodRepository.save(food(r13, "Andhra Chicken Curry", "Fiery Andhra-style chicken", 240.0, "Non-Veg"));
        foodRepository.save(food(r13, "Gongura Mutton", "Mutton cooked with sorrel leaves", 300.0, "Non-Veg"));
        foodRepository.save(food(r13, "Pesarattu", "Green moong dal dosa", 80.0, "Veg"));
        foodRepository.save(food(r13, "Gutti Vankaya", "Stuffed brinjal curry", 140.0, "Veg"));

        // 14. Shivaji Military Hotel - Jayanagar
        Restaurant r14 = restaurant("Shivaji Military Hotel", "Jayanagar, Bengaluru", 4.4, 12.9254, 77.5938);
        foodRepository.save(food(r14, "Mutton Sukka", "Dry spiced mutton fry", 260.0, "Non-Veg"));
        foodRepository.save(food(r14, "Chicken Curry Rice", "Spicy chicken curry with rice", 180.0, "Non-Veg"));
        foodRepository.save(food(r14, "Ragi Mudde", "Finger millet balls with sambar", 80.0, "Veg"));
        foodRepository.save(food(r14, "Neer Dosa", "Thin rice crepes", 70.0, "Veg"));

        // 15. The Only Place - Museum Road
        Restaurant r15 = restaurant("The Only Place", "Museum Road, Bengaluru", 4.3, 12.9733, 77.6089);
        foodRepository.save(food(r15, "Beef Steak", "Grilled beef steak with sides", 450.0, "Non-Veg"));
        foodRepository.save(food(r15, "Lamb Chops", "Herb-marinated grilled lamb", 520.0, "Non-Veg"));
        foodRepository.save(food(r15, "Mushroom Steak", "Grilled portobello mushroom steak", 320.0, "Veg"));
        foodRepository.save(food(r15, "Apple Pie", "Classic warm apple pie", 150.0, "Veg"));

        // 16. Hole in the Wall Cafe - Vittal Mallya Road
        Restaurant r16 = restaurant("Hole in the Wall Cafe", "Vittal Mallya Road, Bengaluru", 4.2, 12.9738, 77.5964);
        foodRepository.save(food(r16, "Eggs Benedict", "Poached eggs on English muffin", 220.0, "Non-Veg"));
        foodRepository.save(food(r16, "Avocado Toast", "Smashed avocado on sourdough", 180.0, "Veg"));
        foodRepository.save(food(r16, "Pancake Stack", "Fluffy pancakes with maple syrup", 160.0, "Veg"));
        foodRepository.save(food(r16, "Cold Brew Coffee", "Smooth cold brew coffee", 120.0, "Veg"));

        // 17. Fatty Bao - Indiranagar
        Restaurant r17 = restaurant("Fatty Bao", "Indiranagar, Bengaluru", 4.4, 12.9800, 77.6390);
        foodRepository.save(food(r17, "Pork Belly Bao", "Steamed bun with braised pork belly", 280.0, "Non-Veg"));
        foodRepository.save(food(r17, "Chicken Ramen", "Rich chicken broth ramen", 320.0, "Non-Veg"));
        foodRepository.save(food(r17, "Edamame", "Steamed salted edamame", 120.0, "Veg"));
        foodRepository.save(food(r17, "Miso Soup", "Traditional Japanese miso soup", 90.0, "Veg"));

        // 18. Punjabi Dhaba - Whitefield
        Restaurant r18 = restaurant("Punjabi Dhaba", "Whitefield, Bengaluru", 4.3, 12.9698, 77.7499);
        foodRepository.save(food(r18, "Butter Chicken", "Creamy tomato-based chicken curry", 260.0, "Non-Veg"));
        foodRepository.save(food(r18, "Dal Makhani", "Slow-cooked black lentils with butter", 180.0, "Veg"));
        foodRepository.save(food(r18, "Garlic Naan", "Soft garlic-topped naan bread", 50.0, "Veg"));
        foodRepository.save(food(r18, "Lassi", "Chilled sweet yogurt drink", 60.0, "Veg"));

        // 19. Smoke House Deli - UB City
        Restaurant r19 = restaurant("Smoke House Deli", "UB City, Bengaluru", 4.3, 12.9716, 77.5946);
        foodRepository.save(food(r19, "Smoked Salmon Bagel", "Cream cheese & smoked salmon", 320.0, "Non-Veg"));
        foodRepository.save(food(r19, "Grilled Chicken Salad", "Fresh greens with grilled chicken", 280.0, "Non-Veg"));
        foodRepository.save(food(r19, "Caprese Salad", "Tomato, mozzarella & basil", 220.0, "Veg"));
        foodRepository.save(food(r19, "Tiramisu", "Classic Italian coffee dessert", 180.0, "Veg"));

        // 20. Byg Brewski - Hennur Road
        Restaurant r20 = restaurant("Byg Brewski Brewing Company", "Hennur Road, Bengaluru", 4.5, 13.0358, 77.6401);
        foodRepository.save(food(r20, "Pulled Pork Sandwich", "Slow-cooked pulled pork in brioche", 320.0, "Non-Veg"));
        foodRepository.save(food(r20, "Loaded Nachos", "Nachos with cheese, jalapeños & sour cream", 220.0, "Veg"));
        foodRepository.save(food(r20, "Chicken Quesadilla", "Grilled chicken in crispy tortilla", 280.0, "Non-Veg"));
        foodRepository.save(food(r20, "Brownie Sundae", "Warm brownie with vanilla ice cream", 180.0, "Veg"));
    }
}
