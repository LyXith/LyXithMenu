package org.lyxith.lyxithmenu.menu;

import static java.lang.Float.NaN;

public class MenuInit {
    public static float Dis = NaN;
    public static float Dsx = NaN;
    public static float Dsy = NaN;
    public static float De = NaN;
    public static void setMagicNumber(Integer theme) {
        if (theme == null || theme < 1 || theme > 2) {
            theme = 1;
        }
        switch (theme) {
            case 1:
                Dis = 1.0f / 10;
                Dsx = 2.0f / 45;
                Dsy = 1.0f /  30;
                De = 1.0f /  60;
                break;
            case 2:
                Dis = 1.0f /  9;
                Dsx = 1.0f /  30;
                Dsy = 1.0f /  45;
                De = 1.0f /  90;
                break;
        }
    }
}
