package vn;

import L7.g;
import L7.h;
import L7.i;
import L7.j;
import L7.k;
import L7.l;
import L7.t;
import L7.u;
import android.content.res.Resources;
import com.kakao.talk.activity.setting.e;
import com.kakao.talk.bubble.universal.data.dto.UniversalContentDataDto;
import com.kakao.talk.bubble.universal.data.dto.UniversalLayoutDataDto;
import com.kakao.talk.bubble.universal.data.dto.UniversalStyleDataDto;
import com.kakao.talk.bubble.universal.data.exception.InvalidUniversalDataException;
import iy0.r;
import iy0.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import wn.UniversalContentData;
import wn.UniversalLayoutData;
import wn.UniversalStyleData;

/* JADX INFO: compiled from: UniversalLayoutDataMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a;\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b!\u0010\"\u001a'\u0010%\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b%\u0010&\u001a#\u0010(\u001a\u0004\u0018\u00010 2\u0006\u0010'\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b(\u0010)\u001a/\u0010-\u001a\u0004\u0018\u00010 2\b\u0010*\u001a\u0004\u0018\u00010\u00042\b\u0010+\u001a\u0004\u0018\u00010\u00042\b\u0010,\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b-\u0010.\u001a\u001b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b0\u00101\u001a\u0097\u0001\u0010?\u001a\u0010\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020 \u0018\u00010=2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001022\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001022\b\u00105\u001a\u0004\u0018\u00010\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001b2\b\u00107\u001a\u0004\u0018\u00010\u001b2\b\u00108\u001a\u0004\u0018\u00010\u001b2\b\u00109\u001a\u0004\u0018\u00010\u001b2\b\u0010:\u001a\u0004\u0018\u00010\u001b2\b\u0010;\u001a\u0004\u0018\u00010\u001b2\b\u0010<\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b?\u0010@\u001a5\u0010D\u001a\u0010\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020 \u0018\u00010=2\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001022\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010E\u001a%\u0010G\u001a\u0004\u0018\u00010 2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001b2\b\u0010F\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bG\u0010H\u001a\u001b\u0010I\u001a\u0004\u0018\u00010>2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bI\u0010J\u001ae\u0010R\u001a\u0010\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020 \u0018\u00010=2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001022\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001022\b\u0010M\u001a\u0004\u0018\u00010\u001b2\b\u0010N\u001a\u0004\u0018\u00010\u001b2\b\u0010O\u001a\u0004\u0018\u00010\u001b2\b\u0010P\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bR\u0010S\u001a5\u0010T\u001a\u0010\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020 \u0018\u00010=2\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001022\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bT\u0010E\u001a\u001b\u0010V\u001a\u0004\u0018\u00010U2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bV\u0010W¨\u0006X"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "Lwn/f;", "u", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;)Lwn/f;", "", "value", "LL7/g;", "d", "(Ljava/lang/String;)LL7/g;", "LL7/j;", "j", "(Ljava/lang/String;)LL7/j;", "LL7/l;", "o", "(Ljava/lang/String;)LL7/l;", "LL7/a;", "a", "(Ljava/lang/String;)LL7/a;", "LL7/h;", "e", "(Ljava/lang/String;)LL7/h;", "LL7/v;", "k", "(Ljava/lang/String;)LL7/v;", "LL7/r;", "q", "(Ljava/lang/String;)LL7/r;", "", "percentValue", "", "auto", "maxRatio", "LL7/u;", "s", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;)LL7/u;", "", "v", "c", "(Ljava/lang/Object;Ljava/lang/Float;)LL7/u;", "iconValue", "n", "(Ljava/lang/String;Ljava/lang/Object;)LL7/u;", "type", "minHeight", "minHeightPercent", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)LL7/u;", "LL7/s;", "r", "(Ljava/lang/String;)LL7/s;", "", "valueList", "percentList", "top", "right", "bottom", "left", "topPercent", "rightPercent", "bottomPercent", "leftPercent", "", "LL7/i;", "f", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Ljava/util/Map;", "values", "LL7/t;", "unit", "h", "(Ljava/util/List;LL7/t;)Ljava/util/Map;", "percent", "i", "(Ljava/lang/Float;Ljava/lang/Float;)LL7/u;", "g", "(Ljava/lang/String;)LL7/i;", "gap", "gapPercent", "column", "row", "columnPercent", "rowPercent", "LL7/k;", "l", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Ljava/util/Map;", "m", "LL7/b;", "b", "(Ljava/lang/String;)LL7/b;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final L7.a a(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1881872635:
                    if (lowerCase.equals("stretch")) {
                        return L7.a.STRETCH;
                    }
                    break;
                case -1720785339:
                    if (lowerCase.equals("baseline")) {
                        return L7.a.BASELINE;
                    }
                    break;
                case -1364013995:
                    if (lowerCase.equals("center")) {
                        return L7.a.CENTER;
                    }
                    break;
                case -46581362:
                    if (lowerCase.equals("flex-start")) {
                        return L7.a.FLEX_START;
                    }
                    break;
                case 3005871:
                    if (lowerCase.equals("auto")) {
                        return L7.a.AUTO;
                    }
                    break;
                case 441309761:
                    if (lowerCase.equals("space-between")) {
                        return L7.a.SPACE_BETWEEN;
                    }
                    break;
                case 1742952711:
                    if (lowerCase.equals("flex-end")) {
                        return L7.a.FLEX_END;
                    }
                    break;
                case 1937124468:
                    if (lowerCase.equals("space-around")) {
                        return L7.a.SPACE_AROUND;
                    }
                    break;
                case 2055030478:
                    if (lowerCase.equals("space-evenly")) {
                        return L7.a.SPACE_EVENLY;
                    }
                    break;
            }
        }
        return null;
    }

    public static final L7.b b(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.e(lowerCase, "border-box")) {
            return L7.b.BORDER_BOX;
        }
        if (Intrinsics.e(lowerCase, "content-box")) {
            return L7.b.CONTENT_BOX;
        }
        return null;
    }

    public static final u c(Object obj, Float f) {
        if (obj instanceof Number) {
            return new u(((Number) obj).floatValue(), t.POINT);
        }
        if (obj instanceof String) {
            if (s.J((String) obj, "auto", true)) {
                return new u(Float.NaN, t.AUTO);
            }
            if (s.Y((String) obj, "@ico", false, 2, (Object) null)) {
                return n((String) obj, f);
            }
            if (s.Y((String) obj, "@", false, 2, (Object) null)) {
                Float fC = un.b.c(un.b.a, null, (String) obj, 1, null);
                if (fC != null) {
                    return new u(fC.floatValue(), t.POINT);
                }
                return null;
            }
            if (!StringsKt__StringsKt.z0((CharSequence) obj)) {
                return u.a((String) obj);
            }
        }
        return null;
    }

    public static final g d(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 107498) {
                if (iHashCode != 113258) {
                    if (iHashCode == 1946980603 && lowerCase.equals("inherit")) {
                        return g.INHERIT;
                    }
                } else if (lowerCase.equals("rtl")) {
                    return g.RTL;
                }
            } else if (lowerCase.equals("ltr")) {
                return g.LTR;
            }
        }
        return null;
    }

    public static final h e(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -567321830) {
                if (iHashCode != 3145721) {
                    if (iHashCode == 3387192 && lowerCase.equals("none")) {
                        return h.NONE;
                    }
                } else if (lowerCase.equals("flex")) {
                    return h.FLEX;
                }
            } else if (lowerCase.equals("contents")) {
                return h.CONTENTS;
            }
        }
        return null;
    }

    public static final Map<i, u> f(List<Float> list, List<Float> list2, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, String str) {
        if (list != null) {
            return h(list, t.POINT);
        }
        if (list2 != null) {
            return h(list2, t.PERCENT);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        u uVarI = i(f, f5);
        if (uVarI != null) {
            linkedHashMap.put(i.TOP, uVarI);
        }
        u uVarI2 = i(f2, f6);
        if (uVarI2 != null) {
            linkedHashMap.put(i.RIGHT, uVarI2);
        }
        u uVarI3 = i(f3, f7);
        if (uVarI3 != null) {
            linkedHashMap.put(i.BOTTOM, uVarI3);
        }
        u uVarI4 = i(f4, f8);
        if (uVarI4 != null) {
            linkedHashMap.put(i.LEFT, uVarI4);
        }
        i iVarG = g(str);
        if (iVarG != null) {
            linkedHashMap.put(iVarG, new u(Float.NaN, t.AUTO));
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final i g(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1984141450:
                    if (lowerCase.equals("vertical")) {
                        return i.VERTICAL;
                    }
                    break;
                case -1383228885:
                    if (lowerCase.equals("bottom")) {
                        return i.BOTTOM;
                    }
                    break;
                case 96673:
                    if (lowerCase.equals("all")) {
                        return i.ALL;
                    }
                    break;
                case 100571:
                    if (lowerCase.equals("end")) {
                        return i.END;
                    }
                    break;
                case 115029:
                    if (lowerCase.equals("top")) {
                        return i.TOP;
                    }
                    break;
                case 3317767:
                    if (lowerCase.equals("left")) {
                        return i.LEFT;
                    }
                    break;
                case 108511772:
                    if (lowerCase.equals("right")) {
                        return i.RIGHT;
                    }
                    break;
                case 109757538:
                    if (lowerCase.equals("start")) {
                        return i.START;
                    }
                    break;
                case 1387629604:
                    if (lowerCase.equals("horizontal")) {
                        return i.HORIZONTAL;
                    }
                    break;
            }
        }
        return null;
    }

    public static final Map<i, u> h(List<Float> list, t tVar) {
        List listZip;
        List<Float> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            int size = list.size();
            if (size == 1) {
                listZip = CollectionsKt.zip(kotlin.collections.i.listOf(i.ALL), list);
            } else if (size == 2) {
                listZip = CollectionsKt.zip(CollectionsKt.listOf(new i[]{i.VERTICAL, i.HORIZONTAL}), list);
            } else {
                if (size != 4) {
                    return null;
                }
                listZip = CollectionsKt.zip(CollectionsKt.listOf(new i[]{i.TOP, i.RIGHT, i.BOTTOM, i.LEFT}), list);
            }
            List<Pair> list3 = listZip;
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.b.h(v.e(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
            for (Pair pair : list3) {
                Pair pairA = TuplesKt.a((i) pair.c(), new u(((Number) pair.d()).floatValue(), tVar));
                linkedHashMap.put(pairA.g(), pairA.h());
            }
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return null;
    }

    public static final u i(Float f, Float f2) {
        if (f != null) {
            return new u(f.floatValue(), t.POINT);
        }
        if (f2 != null) {
            return new u(f2.floatValue(), t.PERCENT);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final j j(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1448970769:
                    if (lowerCase.equals("row-reverse")) {
                        return j.ROW_REVERSE;
                    }
                    break;
                case -1354837162:
                    if (lowerCase.equals("column")) {
                        return j.COLUMN;
                    }
                    break;
                case 113114:
                    if (lowerCase.equals("row")) {
                        return j.ROW;
                    }
                    break;
                case 1272730475:
                    if (lowerCase.equals("column-reverse")) {
                        return j.COLUMN_REVERSE;
                    }
                    break;
            }
        }
        return null;
    }

    public static final L7.v k(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -749527969) {
                if (iHashCode != 3657802) {
                    if (iHashCode == 2064209110 && lowerCase.equals("no-wrap")) {
                        return L7.v.NO_WRAP;
                    }
                } else if (lowerCase.equals("wrap")) {
                    return L7.v.WRAP;
                }
            } else if (lowerCase.equals("wrap-reverse")) {
                return L7.v.WRAP_REVERSE;
            }
        }
        return null;
    }

    public static final Map<k, u> l(List<Float> list, List<Float> list2, Float f, Float f2, Float f3, Float f4) {
        if (list != null) {
            return m(list, t.POINT);
        }
        if (list2 != null) {
            return m(list2, t.PERCENT);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        u uVarI = i(f, f3);
        if (uVarI != null) {
            linkedHashMap.put(k.COLUMN, uVarI);
        }
        u uVarI2 = i(f2, f4);
        if (uVarI2 != null) {
            linkedHashMap.put(k.ROW, uVarI2);
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    public static final Map<k, u> m(List<Float> list, t tVar) {
        List listZip;
        List<Float> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            int size = list.size();
            if (size == 1) {
                listZip = CollectionsKt.zip(kotlin.collections.i.listOf(k.ALL), list);
            } else {
                if (size != 2) {
                    return null;
                }
                listZip = CollectionsKt.zip(CollectionsKt.listOf(new k[]{k.COLUMN, k.ROW}), list);
            }
            List<Pair> list3 = listZip;
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.b.h(v.e(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
            for (Pair pair : list3) {
                Pair pairA = TuplesKt.a((k) pair.c(), new u(((Number) pair.d()).floatValue(), tVar));
                linkedHashMap.put(pairA.g(), pairA.h());
            }
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return null;
    }

    public static final u n(String str, Object obj) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            Integer numU = r.u(StringsKt__StringsKt.T0(str, "@ico"));
            if (numU == null) {
                return null;
            }
            float fIntValue = numU.intValue();
            float fC = ((e.Companion.c() + fIntValue) * Resources.getSystem().getDisplayMetrics().scaledDensity) / Resources.getSystem().getDisplayMetrics().density;
            Number number = obj instanceof Number ? (Number) obj : null;
            objB = Result.b(new u(Math.min(fC, fIntValue * (number != null ? number.floatValue() : 1.0f)), t.POINT));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        return (u) (Result.g(objB) ? null : objB);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final l o(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1364013995:
                    if (lowerCase.equals("center")) {
                        return l.CENTER;
                    }
                    break;
                case -46581362:
                    if (lowerCase.equals("flex-start")) {
                        return l.FLEX_START;
                    }
                    break;
                case 441309761:
                    if (lowerCase.equals("space-between")) {
                        return l.SPACE_BETWEEN;
                    }
                    break;
                case 1742952711:
                    if (lowerCase.equals("flex-end")) {
                        return l.FLEX_END;
                    }
                    break;
                case 1937124468:
                    if (lowerCase.equals("space-around")) {
                        return l.SPACE_AROUND;
                    }
                    break;
                case 2055030478:
                    if (lowerCase.equals("space-evenly")) {
                        return l.SPACE_EVENLY;
                    }
                    break;
            }
        }
        return null;
    }

    public static final u p(String str, String str2, Float f) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return Intrinsics.e(lowerCase, "line") ? new u(1.0f, t.POINT) : t(str2, f, null, null, 12, null);
    }

    public static final L7.r q(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1217487446) {
                if (iHashCode != -907680051) {
                    if (iHashCode == 466743410 && lowerCase.equals("visible")) {
                        return L7.r.VISIBLE;
                    }
                } else if (lowerCase.equals("scroll")) {
                    return L7.r.SCROLL;
                }
            } else if (lowerCase.equals("hidden")) {
                return L7.r.HIDDEN;
            }
        }
        return null;
    }

    public static final L7.s r(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -892481938) {
                if (iHashCode != -554435892) {
                    if (iHashCode == 1728122231 && lowerCase.equals("absolute")) {
                        return L7.s.ABSOLUTE;
                    }
                } else if (lowerCase.equals("relative")) {
                    return L7.s.RELATIVE;
                }
            } else if (lowerCase.equals("static")) {
                return L7.s.STATIC;
            }
        }
        return null;
    }

    public static final u s(String str, Float f, Boolean bool, Float f2) {
        if (f != null && !Float.isNaN(f.floatValue())) {
            return new u(f.floatValue(), t.PERCENT);
        }
        if (str != null) {
            return c(str, f2);
        }
        if (Intrinsics.e(bool, Boolean.TRUE)) {
            return new u(Float.NaN, t.AUTO);
        }
        return null;
    }

    public static /* synthetic */ u t(String str, Float f, Boolean bool, Float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            f2 = null;
        }
        return s(str, f, bool, f2);
    }

    public static final UniversalLayoutData u(UniversalLayoutDataDto universalLayoutDataDto) {
        Intrinsics.j(universalLayoutDataDto, "<this>");
        String id = universalLayoutDataDto.getId();
        String type = universalLayoutDataDto.getType();
        if (type == null) {
            throw new InvalidUniversalDataException("L type is required");
        }
        UniversalContentDataDto value = universalLayoutDataDto.getValue();
        ArrayList arrayList = null;
        UniversalContentData universalContentDataB = value != null ? a.b(value) : null;
        UniversalStyleDataDto style = universalLayoutDataDto.getStyle();
        UniversalStyleData universalStyleDataC = style != null ? d.c(style) : null;
        List<UniversalLayoutDataDto> listK = universalLayoutDataDto.k();
        if (listK != null) {
            if (listK.isEmpty()) {
                listK = null;
            }
            if (listK != null) {
                List<UniversalLayoutDataDto> list = listK;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(u((UniversalLayoutDataDto) it.next()));
                }
            }
        }
        return new UniversalLayoutData(id, type, universalContentDataB, universalStyleDataC, arrayList, d(universalLayoutDataDto.getDirection()), j(universalLayoutDataDto.getFlexDirection()), o(universalLayoutDataDto.getJustifyContent()), a(universalLayoutDataDto.getAlignContent()), a(universalLayoutDataDto.getAlignItems()), a(universalLayoutDataDto.getAlignSelf()), r(universalLayoutDataDto.getPositionType()), k(universalLayoutDataDto.getFlexWrap()), q(universalLayoutDataDto.getOverflow()), e(universalLayoutDataDto.getDisplay()), universalLayoutDataDto.getFlex(), universalLayoutDataDto.getFlexGrow(), universalLayoutDataDto.getFlexShrink(), t(universalLayoutDataDto.getFlexBasis(), universalLayoutDataDto.getFlexBasisPercent(), universalLayoutDataDto.getFlexBasisAuto(), null, 8, null), f(universalLayoutDataDto.k0(), universalLayoutDataDto.o0(), universalLayoutDataDto.getPositionTop(), universalLayoutDataDto.getPositionRight(), universalLayoutDataDto.getPositionBottom(), universalLayoutDataDto.getPositionLeft(), universalLayoutDataDto.getPositionPercentTop(), universalLayoutDataDto.getPositionPercentRight(), universalLayoutDataDto.getPositionPercentRight(), universalLayoutDataDto.getPositionPercentLeft(), universalLayoutDataDto.getPositionAuto()), f(universalLayoutDataDto.G(), universalLayoutDataDto.K(), universalLayoutDataDto.getMarginTop(), universalLayoutDataDto.getMarginRight(), universalLayoutDataDto.getMarginBottom(), universalLayoutDataDto.getMarginLeft(), universalLayoutDataDto.getMarginPercentTop(), universalLayoutDataDto.getMarginPercentRight(), universalLayoutDataDto.getMarginPercentBottom(), universalLayoutDataDto.getMarginPercentLeft(), universalLayoutDataDto.getMarginAuto()), f(universalLayoutDataDto.a0(), universalLayoutDataDto.d0(), universalLayoutDataDto.getPaddingTop(), universalLayoutDataDto.getPaddingRight(), universalLayoutDataDto.getPaddingBottom(), universalLayoutDataDto.getPaddingLeft(), universalLayoutDataDto.getPaddingPercentTop(), universalLayoutDataDto.getPaddingPercentRight(), universalLayoutDataDto.getPaddingPercentBottom(), universalLayoutDataDto.getPaddingPercentLeft(), null), f(universalLayoutDataDto.e(), null, universalLayoutDataDto.getBorderTop(), universalLayoutDataDto.getBorderRight(), universalLayoutDataDto.getBorderBottom(), universalLayoutDataDto.getBorderLeft(), null, null, null, null, null), l(universalLayoutDataDto.v(), universalLayoutDataDto.x(), universalLayoutDataDto.getGapColumn(), universalLayoutDataDto.getGapRow(), universalLayoutDataDto.getGapPercentColumn(), universalLayoutDataDto.getGapPercentRow()), b(universalLayoutDataDto.getBoxSizing()), universalLayoutDataDto.getWidth(), universalLayoutDataDto.getWidthPercent(), universalLayoutDataDto.getWidthAuto(), universalLayoutDataDto.getHeight(), universalLayoutDataDto.getHeightPercent(), universalLayoutDataDto.getHeightAuto(), t(universalLayoutDataDto.getMinWidth(), universalLayoutDataDto.getMinWidthPercent(), null, null, 12, null), p(universalLayoutDataDto.getType(), universalLayoutDataDto.getMinHeight(), universalLayoutDataDto.getMinHeightPercent()), t(universalLayoutDataDto.getMaxWidth(), universalLayoutDataDto.getMaxWidthPercent(), null, null, 12, null), t(universalLayoutDataDto.getMaxHeight(), universalLayoutDataDto.getMaxHeightPercent(), null, null, 12, null), universalLayoutDataDto.getAspectRatio());
    }
}
