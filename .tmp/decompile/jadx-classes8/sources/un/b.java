package un;

import IZ.a2;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.kakao.talk.application.App;
import iy0.q;
import iy0.s;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: UniversalResourceManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R,\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001a0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u001e"}, d2 = {"Lun/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "txt", "txtId", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "value", "", "a", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "mContext", "", "b", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Float;", "key", "Landroid/graphics/drawable/Drawable;", "d", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "", "Ljava/util/Map;", "universalDimenMap", "Lkotlin/Pair;", "c", "universalColorMap", "universalStringMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<String, Integer> universalDimenMap = w.n(new Pair[]{TuplesKt.a("@fxxl", 2131167355), TuplesKt.a("@fxl", 2131167353), TuplesKt.a("@fl", 2131167347), TuplesKt.a("@fml", 2131167349), TuplesKt.a("@fm", 2131167348), TuplesKt.a("@fs", 2131167352), TuplesKt.a("@fxs", 2131167354), TuplesKt.a("@fxxs", 2131167356), TuplesKt.a("@frmnormal", 2131167350), TuplesKt.a("@frmwide", 2131167351), TuplesKt.a("@rs", 2131167359), TuplesKt.a("@rm", 2131167358), TuplesKt.a("@rl", 2131167357)});

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Map<String, Pair<Integer, Integer>> universalColorMap = w.n(new Pair[]{TuplesKt.a("@gray990s", new Pair(2131100208, 2131101560)), TuplesKt.a("@gray900s", new Pair(2131100206, 2131101559)), TuplesKt.a("@gray800s", new Pair(2131100204, 2131101558)), TuplesKt.a("@gray700s", new Pair(2131100203, 2131101557)), TuplesKt.a("@gray600s", new Pair(2131100202, 2131101556)), TuplesKt.a("@gray570s", new Pair(2131100201, 2131101555)), TuplesKt.a("@gray550s", new Pair(2131100200, 2131101554)), TuplesKt.a("@gray520s", new Pair(2131100199, 2131101553)), TuplesKt.a("@gray500s", new Pair(2131100198, 2131101552)), TuplesKt.a("@gray400s", new Pair(2131100197, 2131101551)), TuplesKt.a("@gray300s", new Pair(2131100196, 2131101550)), TuplesKt.a("@gray300a", new Pair(2131100195, 2131101549)), TuplesKt.a("@gray200a", new Pair(2131100194, 2131101548)), TuplesKt.a("@gray150a", new Pair(2131100193, 2131101547)), TuplesKt.a("@gray120a", new Pair(2131100192, 2131101546)), TuplesKt.a("@gray100a", new Pair(2131100191, 2131101545)), TuplesKt.a("@gray070s", new Pair(2131100190, 2131101544)), TuplesKt.a("@gray070a", new Pair(2131100189, 2131101543)), TuplesKt.a("@gray050s", new Pair(2131100188, 2131101542)), TuplesKt.a("@gray050a", new Pair(2131100187, 2131101541)), TuplesKt.a("@gray002s", new Pair(2131100186, 2131101540)), TuplesKt.a("@gray001s", new Pair(2131100185, 2131101539)), TuplesKt.a("@gray000s", new Pair(2131100184, 2131101538)), TuplesKt.a("@gray000a", new Pair(2131100183, 2131101537)), TuplesKt.a("@white003s", new Pair(2131100243, 2131101595)), TuplesKt.a("@white002s", new Pair(2131100242, 2131101594)), TuplesKt.a("@white001s", new Pair(2131100241, 2131101593)), TuplesKt.a("@white000s", new Pair(2131100239, 2131101592)), TuplesKt.a("@yellow500s", new Pair(2131100244, 2131101596)), TuplesKt.a("@blue500s", new Pair(2131100167, 2131101524)), TuplesKt.a("@blue300s", new Pair(2131100166, 2131101523)), TuplesKt.a("@red500s", new Pair(2131100225, 2131101576)), TuplesKt.a("@red300a", new Pair(2131100224, 2131101575)), TuplesKt.a("@red120a", new Pair(2131100223, 2131101574)), TuplesKt.a("@green600s", new Pair(2131100218, 2131101568)), TuplesKt.a("@green500s", new Pair(2131100217, 2131101567)), TuplesKt.a("@lightgray900s", new Pair(2131100206, 2131100206)), TuplesKt.a("@lightwhite000s", new Pair(2131100239, 2131100239)), TuplesKt.a("@lightblue500s", new Pair(2131100167, 2131100167)), TuplesKt.a("@darkwhite003s", new Pair(2131101595, 2131101595))});

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Map<String, Integer> universalStringMap = w.n(new Pair[]{TuplesKt.a("universal_string_unavailable", 2132026480), TuplesKt.a("universal_string_unsupported", 2132026481), TuplesKt.a("universal_string_nopreview", 2132026477), TuplesKt.a("universal_string_taplink", 2132026479), TuplesKt.a("universal_string_notfound", 2132026478), TuplesKt.a("universal_string_untrusted", 2132026482), TuplesKt.a("universal_string_adreject", 2132026476), TuplesKt.a("universal_string_updatetitle", 2132026366), TuplesKt.a("universal_string_updatedesc", 2132021386), TuplesKt.a("universal_string_updatebutton", 2132018062), TuplesKt.a("universal_string_dontdisplay", 2132021387)});
    public static final int e = 8;

    public static /* synthetic */ Float c(b bVar, Context context, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        return bVar.b(context, str);
    }

    public final Integer a(Context context, String value) {
        String string;
        Integer numValueOf;
        Object objB;
        Intrinsics.j(context, "context");
        if (value == null) {
            return null;
        }
        String lowerCase = value.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        if (lowerCase == null || (string = StringsKt__StringsKt.K1(lowerCase).toString()) == null) {
            return null;
        }
        if (StringsKt__StringsKt.z0(string)) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        Pair<Integer, Integer> pair = universalColorMap.get(string);
        if (pair != null) {
            int iIntValue = ((Number) pair.c()).intValue();
            int iIntValue2 = ((Number) pair.d()).intValue();
            if (a2.m.c().c0()) {
                iIntValue = iIntValue2;
            }
            numValueOf = Integer.valueOf(iIntValue);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.valueOf(context.getColor(numValueOf.intValue()));
        }
        try {
            Result.Companion companion = Result.D;
            if (!s.Y(string, "#", false, 2, (Object) null)) {
                string = "#" + string;
            }
            objB = Result.b(Integer.valueOf(Color.parseColor(string)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        return (Integer) (Result.g(objB) ? null : objB);
    }

    public final Float b(Context mContext, String value) {
        String string;
        if (mContext == null) {
            mContext = App.I.a();
        }
        if (value == null) {
            return null;
        }
        String lowerCase = value.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        if (lowerCase == null || (string = StringsKt__StringsKt.K1(lowerCase).toString()) == null) {
            return null;
        }
        if (StringsKt__StringsKt.z0(string)) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        Integer num = universalDimenMap.get(string);
        return num != null ? Float.valueOf(mContext.getResources().getDimension(num.intValue()) / Resources.getSystem().getDisplayMetrics().density) : q.s(string);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final Drawable d(Context mContext, String key) {
        Object objB;
        if (mContext == null) {
            mContext = App.I.a();
        }
        c cVarA = c.INSTANCE.a(key);
        if (cVarA == null) {
            return null;
        }
        Integer darkResourceId = a2.m.c().c0() ? cVarA.getDarkResourceId() : null;
        Drawable drawable = mContext.getDrawable(darkResourceId != null ? darkResourceId.intValue() : cVarA.getLightResourceId());
        if (drawable == null) {
            return null;
        }
        a tintColor = cVarA.getTintColor();
        Integer numA = a(mContext, tintColor != null ? tintColor.getKey() : null);
        if (numA == null) {
            return drawable;
        }
        int iIntValue = numA.intValue();
        try {
            Result.Companion companion = Result.D;
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTint(iIntValue);
            objB = Result.b(drawableMutate);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Object obj = drawable;
        if (!Result.g(objB)) {
            obj = objB;
        }
        return (Drawable) obj;
    }

    public final String e(Context context, String txt, String txtId) {
        Intrinsics.j(context, "context");
        if (txtId == null || StringsKt__StringsKt.z0(txtId)) {
            if (txt == null || StringsKt__StringsKt.z0(txt)) {
                return null;
            }
            return txt;
        }
        Map<String, Integer> map = universalStringMap;
        String lowerCase = txtId.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        Integer num = map.get(lowerCase);
        if (num != null) {
            return context.getString(num.intValue());
        }
        return null;
    }
}
