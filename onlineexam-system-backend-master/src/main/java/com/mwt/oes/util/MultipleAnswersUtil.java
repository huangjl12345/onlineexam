package com.mwt.oes.util;

import java.util.Arrays;

public class MultipleAnswersUtil {

    /*
      对字符串进行排序
     */

    public static String ASCIISort(String str) {
        char[] test = new char[str.length()];
        StringBuilder sb = new StringBuilder();
        while (true) {
            //直接读取这行当中的字符串
            String a = str;
            for (int i = 0; i < str.length(); i++) {
                //字符串处理每次读取一位
                test[i] = a.charAt(i);
            }
            Arrays.sort(test);
            for (int i = 0; i < test.length; i++) {
                sb.append(test[i]);
            }
            String trim = sb.toString().trim();
            return trim;
        }
    }
}
