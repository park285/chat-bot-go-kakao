package ry0;

import Sz0.c;
import Sz0.t;
import iy0.s;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: Ur.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PhonemeUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b3\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001e\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b!\u0010\u0018J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u0018J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0007¢\u0006\u0004\b%\u0010\u0018J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\u0018J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0018J\u0017\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0018J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0018J\u0017\u0010)\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,J#\u00101\u001a\u0002002\u0006\u0010\u0013\u001a\u00020\t2\n\u0010/\u001a\u00060-j\u0002`.H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0007¢\u0006\u0004\b3\u0010,J\u001b\u00105\u001a\u0004\u0018\u00010\u00042\b\u00104\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004H\u0007¢\u0006\u0004\b8\u00109J#\u0010:\u001a\u00020\u00162\b\u00104\u001a\u0004\u0018\u00010\u00042\b\u00107\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b:\u00109J#\u0010;\u001a\u00020\u00162\b\u00104\u001a\u0004\u0018\u00010\u00042\b\u00107\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b;\u00109J\u0017\u0010<\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0004H\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b>\u0010 J\u0017\u0010?\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b?\u00106J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u0017\u0010A\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0007¢\u0006\u0004\bA\u00106J\u0017\u0010B\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\bB\u0010\u0012J\u001f\u0010E\u001a\u00020\t2\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004H\u0007¢\u0006\u0004\bH\u00109J\u001f\u0010I\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004H\u0007¢\u0006\u0004\bI\u00109R\u0014\u0010K\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010JR \u0010O\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010J\u0012\u0004\bN\u0010\u0003\u001a\u0004\bL\u0010MR \u0010R\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010J\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bP\u0010MR \u0010U\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010J\u0012\u0004\bT\u0010\u0003\u001a\u0004\bS\u0010MR \u0010X\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010J\u0012\u0004\bW\u0010\u0003\u001a\u0004\bV\u0010MR \u0010[\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010J\u0012\u0004\bZ\u0010\u0003\u001a\u0004\bY\u0010MR \u0010^\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010J\u0012\u0004\b]\u0010\u0003\u001a\u0004\b\\\u0010MR\u0014\u0010_\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010JR\u0014\u0010`\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010JR\u0014\u0010a\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010HR\u0014\u0010b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010H¨\u0006c"}, d2 = {"LUr/n;", "", "<init>", "()V", "", "source", "", "I", "(Ljava/lang/String;)I", "", "first", "G", "(C)I", "codePoint", "H", "(I)I", "koreanChar", "l", "(C)C", "c", "p", "unicode", "", "v", "(C)Z", "z", "", "s", "A", "([C)Z", "u", "r", "(Ljava/lang/String;)Z", "y", "b", "i", "g", "h", "f", "j", "d", "e", "(I)Z", "o", "(C)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "", "a", "(CLjava/lang/StringBuilder;)V", "n", "value", "m", "(Ljava/lang/String;)Ljava/lang/String;", "search", "D", "(Ljava/lang/String;Ljava/lang/String;)Z", "w", "x", "k", "(Ljava/lang/String;)C", "B", "t", "name", "J", "q", "c1", "c2", "F", "(CC)C", "filterKeyword", "C", "E", "[C", "ALPHABETIC_LATIN_ADDITIONAL_EXCEPT", "getHANGUL_FIRST_PHONEME", "()[C", "getHANGUL_FIRST_PHONEME$annotations", "HANGUL_FIRST_PHONEME", "getHANGUL_MIDDLE_PHONEME", "getHANGUL_MIDDLE_PHONEME$annotations", "HANGUL_MIDDLE_PHONEME", "getHANGUL_LAST_PHONEME", "getHANGUL_LAST_PHONEME$annotations", "HANGUL_LAST_PHONEME", "getJAPANESE_FIRST_PHONEME", "getJAPANESE_FIRST_PHONEME$annotations", "JAPANESE_FIRST_PHONEME", "getALPHABET_FIRST_PHONEME", "getALPHABET_FIRST_PHONEME$annotations", "ALPHABET_FIRST_PHONEME", "getNUMERIC_FIRST_PHONEME", "getNUMERIC_FIRST_PHONEME$annotations", "NUMERIC_FIRST_PHONEME", "HANKAKU_KATAKANA", "ZENKAKU_KATAKANA", "HANKAKU_KATAKANA_FIRST_CHAR", "HANKAKU_KATAKANA_LAST_CHAR", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1089n {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final char[] HANKAKU_KATAKANA;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final char HANKAKU_KATAKANA_FIRST_CHAR;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final char HANKAKU_KATAKANA_LAST_CHAR;
    public static final C1089n a = new C1089n();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final char[] ALPHABETIC_LATIN_ADDITIONAL_EXCEPT = {215, 247};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final char[] HANGUL_FIRST_PHONEME = {12593, 12594, 12596, 12599, 12600, 12601, 12609, 12610, 12611, 12613, 12614, 12615, 12616, 12617, 12618, 12619, 12620, 12621, 12622};

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final char[] HANGUL_MIDDLE_PHONEME = {12623, 12624, 12625, 12626, 12627, 12628, 12629, 12630, 12631, 12632, 12633, 12634, 12635, 12636, 12637, 12638, 12639, 12640, 12641, 12642, 12643};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final char[] HANGUL_LAST_PHONEME = {' ', 12593, 12594, 12595, 12596, 12597, 12598, 12599, 12601, 12602, 12603, 12604, 12605, 12606, 12607, 12608, 12609, 12610, 12612, 12613, 12614, 12615, 12616, 12618, 12619, 12620, 12621, 12622};

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final char[] JAPANESE_FIRST_PHONEME = {12354, 12363, 12373, 12383, 12394, 12399, 12414, 12420, 12425, 12431};

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final char[] ALPHABET_FIRST_PHONEME = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final char[] NUMERIC_FIRST_PHONEME = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final char[] ZENKAKU_KATAKANA = {12290, 12300, 12301, 12289, 12539, 12530, 12449, 12451, 12453, 12455, 12457, 12515, 12517, 12519, 12483, 12540, 12450, 12452, 12454, 12456, 12458, 12459, 12461, 12463, 12465, 12467, 12469, 12471, 12473, 12475, 12477, 12479, 12481, 12484, 12486, 12488, 12490, 12491, 12492, 12493, 12494, 12495, 12498, 12501, 12504, 12507, 12510, 12511, 12512, 12513, 12514, 12516, 12518, 12520, 12521, 12522, 12523, 12524, 12525, 12527, 12531, 12443, 12444};
    public static final int m = 8;

    static {
        char[] cArr = {65377, 65378, 65379, 65380, 65381, 65382, 65383, 65384, 65385, 65386, 65387, 65388, 65389, 65390, 65391, 65392, 65393, 65394, 65395, 65396, 65397, 65398, 65399, 65400, 65401, 65402, 65403, 65404, 65405, 65406, 65407, 65408, 65409, 65410, 65411, 65412, 65413, 65414, 65415, 65416, 65417, 65418, 65419, 65420, 65421, 65422, 65423, 65424, 65425, 65426, 65427, 65428, 65429, 65430, 65431, 65432, 65433, 65434, 65435, 65436, 65437, 65438, 65439};
        HANKAKU_KATAKANA = cArr;
        HANKAKU_KATAKANA_FIRST_CHAR = cArr[0];
        HANKAKU_KATAKANA_LAST_CHAR = cArr[cArr.length - 1];
    }

    @JvmStatic
    public static final boolean A(char[] s) {
        Intrinsics.j(s, "s");
        for (char c : s) {
            if (z(c)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean B(String s) {
        Intrinsics.j(s, "s");
        if (t.r(s)) {
            return false;
        }
        char[] charArray = s.toCharArray();
        Intrinsics.i(charArray, "toCharArray(...)");
        for (char c : charArray) {
            if (12353 <= c && c < 12448) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean C(String filterKeyword, String search) {
        Intrinsics.j(filterKeyword, "filterKeyword");
        Intrinsics.j(search, "search");
        String strL = new Regex("\\s").l(filterKeyword, "");
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault(...)");
        String lowerCase = strL.toLowerCase(locale);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        String strL2 = new Regex("\\s").l(search, "");
        if (w(lowerCase, strL2)) {
            return true;
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics.i(locale2, "getDefault(...)");
        String lowerCase2 = strL2.toLowerCase(locale2);
        Intrinsics.i(lowerCase2, "toLowerCase(...)");
        if (StringsKt__StringsKt.f0(lowerCase, lowerCase2, false, 2, (Object) null) || D(lowerCase, strL2)) {
            return true;
        }
        char[] charArray = strL2.toCharArray();
        Intrinsics.i(charArray, "toCharArray(...)");
        if (A(charArray)) {
            return t.b(t(strL2), t(lowerCase));
        }
        return false;
    }

    @JvmStatic
    public static final boolean D(String value, String search) {
        int iW0;
        Intrinsics.j(value, "value");
        Intrinsics.j(search, "search");
        String strM = m(value);
        String strM2 = m(search);
        if (strM == null || strM2 == null || !StringsKt__StringsKt.f0(strM, strM2, false, 2, (Object) null)) {
            return false;
        }
        int i = 0;
        while (i <= value.length() - search.length() && (iW0 = StringsKt__StringsKt.w0(strM, strM2, i, false, 4, (Object) null)) >= 0) {
            int i2 = iW0 + 1;
            int i3 = 0;
            while (i3 < search.length()) {
                int i4 = iW0 + i3;
                if (strM.charAt(i4) != search.charAt(i3) && value.charAt(i4) != search.charAt(i3)) {
                    if (i3 != search.length() - 1) {
                        break;
                    }
                    String strN = n(search.charAt(i3));
                    String strN2 = n(value.charAt(i4));
                    int i5 = i4 + 1;
                    if (i5 < value.length()) {
                        strN2 = strN2 + strM.charAt(i5);
                    }
                    if (StringsKt__StringsKt.w0(strN2, strN, 0, false, 6, (Object) null) != 0) {
                        break;
                    }
                }
                i3++;
            }
            if (i3 == search.length()) {
                return true;
            }
            i = i2;
        }
        return false;
    }

    @JvmStatic
    public static final boolean E(String filterKeyword, String search) {
        Intrinsics.j(filterKeyword, "filterKeyword");
        Intrinsics.j(search, "search");
        String strL = new Regex("\\s").l(filterKeyword, "");
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault(...)");
        String lowerCase = strL.toLowerCase(locale);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        if (x(lowerCase, search)) {
            return true;
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics.i(locale2, "getDefault(...)");
        String lowerCase2 = search.toLowerCase(locale2);
        Intrinsics.i(lowerCase2, "toLowerCase(...)");
        return s.Y(lowerCase, lowerCase2, false, 2, (Object) null);
    }

    @JvmStatic
    public static final String J(String name) {
        char cCharAt;
        char cQ;
        Intrinsics.j(name, "name");
        if (name.length() == 0) {
            return name;
        }
        int i = 0;
        if (name.length() == 1) {
            char cQ2 = a.q(name.charAt(0));
            StringBuilder sb = new StringBuilder();
            sb.append(cQ2);
            return sb.toString();
        }
        StringBuffer stringBuffer = new StringBuffer(name);
        while (i < stringBuffer.length() - 1) {
            char cCharAt2 = stringBuffer.charAt(i);
            int i2 = i + 1;
            char cCharAt3 = stringBuffer.charAt(i2);
            C1089n c1089n = a;
            char cF = c1089n.F(cCharAt2, cCharAt3);
            if (cF != cCharAt2) {
                stringBuffer.setCharAt(i, cF);
                stringBuffer.deleteCharAt(i2);
            } else {
                char cQ3 = c1089n.q(cCharAt2);
                if (cQ3 != cCharAt2) {
                    stringBuffer.setCharAt(i, cQ3);
                }
            }
            i = i2;
        }
        if (i < stringBuffer.length() && (cQ = a.q((cCharAt = stringBuffer.charAt(i)))) != cCharAt) {
            stringBuffer.setCharAt(i, cQ);
        }
        String string = stringBuffer.toString();
        Intrinsics.g(string);
        return string;
    }

    @JvmStatic
    public static final void a(char c, StringBuilder sb) {
        Intrinsics.j(sb, "sb");
        C1089n c1089n = a;
        if (!c1089n.v(c)) {
            sb.append(c);
            return;
        }
        int i = c - 44032;
        int i2 = i % 28;
        int i3 = (i - i2) / 28;
        sb.append(c1089n.o(HANGUL_FIRST_PHONEME[i3 / 21]));
        sb.append(c1089n.o(HANGUL_MIDDLE_PHONEME[i3 % 21]));
        if (i2 > 0) {
            sb.append(c1089n.o(HANGUL_LAST_PHONEME[i2]));
        }
    }

    @JvmStatic
    public static final boolean g(char c) {
        return Arrays.binarySearch(HANGUL_FIRST_PHONEME, c) > -1;
    }

    @JvmStatic
    public static final boolean h(char c) {
        return Arrays.binarySearch(JAPANESE_FIRST_PHONEME, c) > -1;
    }

    @JvmStatic
    public static final char k(String value) {
        Intrinsics.j(value, "value");
        if (t.r(value)) {
            return ' ';
        }
        char cCharAt = value.charAt(0);
        C1089n c1089n = a;
        return c1089n.v(cCharAt) ? c1089n.l(cCharAt) : z(cCharAt) ? c1089n.p(cCharAt) : Character.toLowerCase(cCharAt);
    }

    @JvmStatic
    public static final String m(String value) {
        if (value == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char cCharAt = value.charAt(i);
            C1089n c1089n = a;
            if (c1089n.v(cCharAt)) {
                sb.append(c1089n.l(cCharAt));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    @JvmStatic
    public static final String n(char c) {
        StringBuilder sb = new StringBuilder();
        a(c, sb);
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final boolean r(String s) {
        Intrinsics.j(s, "s");
        char[] charArray = s.toCharArray();
        Intrinsics.i(charArray, "toCharArray(...)");
        for (char c : charArray) {
            if (u(c)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final String t(String s) {
        Intrinsics.j(s, "s");
        if (t.r(s)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = s.length();
        for (int i = 0; i < length; i++) {
            if (y(s.charAt(i))) {
                sb.append(a.s(s.charAt(i)));
            } else {
                sb.append(s.charAt(i));
            }
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final boolean u(char c) {
        return 65377 <= c && c < 65440;
    }

    @JvmStatic
    public static final boolean w(String value, String search) {
        if (value == null || search == null) {
            return value != null || search == value;
        }
        String strM = m(value);
        Intrinsics.g(strM);
        return StringsKt__StringsKt.f0(strM, search, false, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean x(String value, String search) {
        if (value == null || search == null) {
            return value != null || search == value;
        }
        String strM = m(value);
        return strM != null && s.Y(strM, search, false, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean y(char unicode) {
        return 12353 <= unicode && unicode < 12448;
    }

    @JvmStatic
    public static final boolean z(char unicode) {
        if (12353 > unicode || unicode >= 12535) {
            return 65377 <= unicode && unicode < 65440;
        }
        return true;
    }

    public final char F(char c1, char c2) {
        switch (c2) {
            case 65438:
                if (StringsKt__StringsKt.v0("ｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾊﾋﾌﾍﾎ", c1, 0, false, 6, (Object) null) <= -1) {
                    return c1;
                }
                switch (c1) {
                    case 65398:
                        return (char) 12460;
                    case 65399:
                        return (char) 12462;
                    case 65400:
                        return (char) 12464;
                    case 65401:
                        return (char) 12466;
                    case 65402:
                        return (char) 12468;
                    case 65403:
                        return (char) 12470;
                    case 65404:
                        return (char) 12472;
                    case 65405:
                        return (char) 12474;
                    case 65406:
                        return (char) 12476;
                    case 65407:
                        return (char) 12478;
                    case 65408:
                        return (char) 12480;
                    case 65409:
                        return (char) 12482;
                    case 65410:
                        return (char) 12485;
                    case 65411:
                        return (char) 12487;
                    case 65412:
                        return (char) 12489;
                    default:
                        switch (c1) {
                            case 65418:
                                return (char) 12496;
                            case 65419:
                                return (char) 12499;
                            case 65420:
                                return (char) 12502;
                            case 65421:
                                return (char) 12505;
                            case 65422:
                                return (char) 12508;
                            default:
                                return c1;
                        }
                }
            case 65439:
                if (StringsKt__StringsKt.v0("ﾊﾋﾌﾍﾎ", c1, 0, false, 6, (Object) null) <= -1) {
                    return c1;
                }
                switch (c1) {
                    case 65418:
                        return (char) 12497;
                    case 65419:
                        return (char) 12500;
                    case 65420:
                        return (char) 12503;
                    case 65421:
                        return (char) 12506;
                    case 65422:
                        return (char) 12509;
                    default:
                        return c1;
                }
            default:
                return c1;
        }
    }

    public final int G(char first) {
        if (g(first)) {
            return 1;
        }
        if (b(first)) {
            return 3;
        }
        if (i(first)) {
            return 8;
        }
        if (h(first)) {
            return 2;
        }
        if (f(first)) {
            return 4;
        }
        if (j(first)) {
            return 5;
        }
        if (c(first)) {
            return 6;
        }
        return d(first) ? 7 : 9;
    }

    public final int H(int codePoint) {
        return e(codePoint) ? 7 : 9;
    }

    public final int I(String source) {
        Intrinsics.j(source, "source");
        return G(k(source));
    }

    public final boolean b(char c) {
        if (Arrays.binarySearch(ALPHABET_FIRST_PHONEME, c) > -1) {
            return true;
        }
        if (192 > c || c >= 592 || c.h(ALPHABETIC_LATIN_ADDITIONAL_EXCEPT, c)) {
            return 7680 <= c && c < 7936;
        }
        return true;
    }

    public final boolean c(char c) {
        if (1536 > c || c >= 1792) {
            return 1872 <= c && c < 1920;
        }
        return true;
    }

    public final boolean d(char c) {
        if (19968 > c || c >= 40960) {
            return 13312 <= c && c < 19904;
        }
        return true;
    }

    public final boolean e(int codePoint) {
        return 131072 <= codePoint && codePoint < 173792;
    }

    public final boolean f(char c) {
        return 1024 <= c && c < 1328;
    }

    public final boolean i(char c) {
        return Arrays.binarySearch(NUMERIC_FIRST_PHONEME, c) > -1;
    }

    public final boolean j(char c) {
        return 3585 <= c && c < 3676;
    }

    public final char l(char koreanChar) {
        if (!v(koreanChar)) {
            return koreanChar;
        }
        return HANGUL_FIRST_PHONEME[(koreanChar - 44032) / 588];
    }

    public final String o(char c) {
        if (c == 12594) {
            return "ㄱㄱ";
        }
        if (c == 12595) {
            return "ㄱㅅ";
        }
        if (c == 12597) {
            return "ㄴㅈ";
        }
        if (c == 12598) {
            return "ㄴㅎ";
        }
        if (c == 12600) {
            return "ㄷㄷ";
        }
        if (c == 12614) {
            return "ㅅㅅ";
        }
        if (c == 12617) {
            return "ㅈㅈ";
        }
        if (c == 12642) {
            return "ㅡㅣ";
        }
        if (c == 12611) {
            return "ㅂㅂ";
        }
        if (c == 12612) {
            return "ㅂㅅ";
        }
        switch (c) {
            case 12602:
                return "ㄹㄱ";
            case 12603:
                return "ㄹㅁ";
            case 12604:
                return "ㄹㅂ";
            case 12605:
                return "ㄹㅅ";
            case 12606:
                return "ㄹㅌ";
            case 12607:
                return "ㄹㅍ";
            case 12608:
                return "ㄹㅎ";
            default:
                switch (c) {
                    case 12632:
                    case 12633:
                        return "ㅗㅏ";
                    case 12634:
                        return "ㅗㅣ";
                    default:
                        switch (c) {
                            case 12637:
                                return "ㅜㅓ";
                            case 12638:
                                return "ㅜㅔ";
                            case 12639:
                                return "ㅜㅣ";
                            default:
                                return String.valueOf(c);
                        }
                }
        }
    }

    public final char p(char c) {
        int i = y(c) ? c - 12353 : c - 12449;
        char c2 = 0;
        if (i < 0 || i >= 10) {
            if (10 <= i && i < 20) {
                c2 = 1;
            } else if (20 <= i && i < 30) {
                c2 = 2;
            } else if (30 <= i && i < 41) {
                c2 = 3;
            } else if (41 <= i && i < 46) {
                c2 = 4;
            } else if (46 <= i && i < 61) {
                c2 = 5;
            } else if (61 <= i && i < 66) {
                c2 = 6;
            } else if (66 <= i && i < 72) {
                c2 = 7;
            } else if (72 <= i && i < 77) {
                c2 = '\b';
            } else if (77 <= i && i < 84) {
                c2 = '\t';
            }
        }
        return JAPANESE_FIRST_PHONEME[c2];
    }

    public final char q(char c) {
        char c2 = HANKAKU_KATAKANA_FIRST_CHAR;
        return (c > HANKAKU_KATAKANA_LAST_CHAR || c2 > c) ? c : ZENKAKU_KATAKANA[c - c2];
    }

    public final char s(char c) {
        return (char) (c + '`');
    }

    public final boolean v(char unicode) {
        return 44032 <= unicode && unicode < 55204;
    }
}
