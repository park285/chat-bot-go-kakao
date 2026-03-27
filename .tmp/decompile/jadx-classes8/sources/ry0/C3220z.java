package ry0;

import Dr.c;
import android.net.Uri;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakao.talk.commerce.api.MiniWebBannerItem;
import iy0.r;
import iy0.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rx0.a;
import ry0.O;
import uy0.B;
import uy0.C;
import uy0.G;
import uy0.I;
import uy0.Q;
import uy0.T;
import uy0.i;

/* JADX INFO: renamed from: sp.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceGiftMiniWebViewViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\rJ\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0004J\u0015\u0010#\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0005¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010(\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u0004\u0018\u00010\"*\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010+J'\u00100\u001a\u0012\u0012\u0004\u0012\u00020\"0.j\b\u0012\u0004\u0012\u00020\"`/2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\"028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\"068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0015028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00104R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u0015068\u0006¢\u0006\f\n\u0004\b>\u00108\u001a\u0004\b?\u0010:R\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001f\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR$\u0010R\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR6\u0010\\\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070Vj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u0005028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u00104R\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020\u0005068\u0006¢\u0006\f\n\u0004\b_\u00108\u001a\u0004\b`\u0010:¨\u0006b"}, d2 = {"Lsp/z;", "Landroidx/lifecycle/i0;", "", "<init>", "()V", "", "e2", "", "url", "h2", "(Ljava/lang/String;)Ljava/lang/String;", "input", "v2", "(Ljava/lang/String;)V", "", "height", "w2", "(Ljava/lang/Number;)V", "heightString", "x2", "A2", "", "isExpanded", "u2", "(Z)V", "data", "", "initialInputChannelId", "initialReceiversInfo", "initialLinkifyId", "initialChatId", "p2", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "r2", "", "t2", "(J)V", "m2", "Landroid/net/Uri;", "uri", "o2", "(Landroid/net/Uri;)Z", "f2", "(Ljava/lang/String;)Ljava/lang/Long;", "Lorg/json/JSONArray;", "jsonArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "q2", "(Lorg/json/JSONArray;)Ljava/util/ArrayList;", "Luy0/B;", "C", "Luy0/B;", "_sheetHeight", "Luy0/G;", "D", "Luy0/G;", "l2", "()Luy0/G;", "sheetHeight", "E", "_isExpanded", "F", "n2", "Luy0/C;", "Lsp/a;", "G", "Luy0/C;", "_commerceData", "Luy0/Q;", "H", "Luy0/Q;", "g2", "()Luy0/Q;", "commerceData", "Lcom/kakao/talk/commerce/api/MiniWebBannerItem;", "I", "Lcom/kakao/talk/commerce/api/MiniWebBannerItem;", "k2", "()Lcom/kakao/talk/commerce/api/MiniWebBannerItem;", "s2", "(Lcom/kakao/talk/commerce/api/MiniWebBannerItem;)V", "miniWebBannerItem", "J", "Ljava/lang/Long;", "storedPortraitHeight", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "K", "Ljava/util/LinkedHashMap;", "i2", "()Ljava/util/LinkedHashMap;", "heightRegExpressionMap", "L", "_initEvent", "M", "j2", "initEvent", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3220z extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final B<Long> _sheetHeight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final G<Long> sheetHeight;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final B<Boolean> _isExpanded;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final G<Boolean> isExpanded;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final C<CommerceData> _commerceData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Q<CommerceData> commerceData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public MiniWebBannerItem miniWebBannerItem;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public Long storedPortraitHeight;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final LinkedHashMap<String, String> heightRegExpressionMap;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final B<Unit> _initEvent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final G<Unit> initEvent;

    /* JADX INFO: renamed from: sp.z$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: CommerceGiftMiniWebViewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewViewModel$initialized$1", f = "CommerceGiftMiniWebViewViewModel.kt", l = {210}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3220z.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = C3220z.this._initEvent;
                Unit unit = Unit.a;
                this.C = 1;
                if (b.emit(unit, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: sp.z$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: CommerceGiftMiniWebViewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewViewModel$updateExpanded$1", f = "CommerceGiftMiniWebViewViewModel.kt", l = {139}, m = "invokeSuspend")
    public static final class C3221b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ boolean E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3221b(boolean z, Continuation<? super C3221b> continuation) {
            super(2, continuation);
            this.E = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3220z.this.new C3221b(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = C3220z.this._isExpanded;
                Boolean boolA = Boxing.a(this.E);
                this.C = 1;
                if (b.emit(boolA, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: sp.z$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: CommerceGiftMiniWebViewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewViewModel$updateSheetHeight$1", f = "CommerceGiftMiniWebViewViewModel.kt", l = {107}, m = "invokeSuspend")
    public static final class C3222c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String D;
        public final /* synthetic */ C3220z E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3222c(String str, C3220z c3220z, Continuation<? super C3222c> continuation) {
            super(2, continuation);
            this.D = str;
            this.E = c3220z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3222c(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Long lF2;
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                String str = this.D;
                long jLongValue = (str == null || (lF2 = this.E.f2(str)) == null) ? -1L : lF2.longValue();
                if (this.D != null) {
                    this.E.u2(true);
                }
                B b = this.E._sheetHeight;
                Long lE = Boxing.e(jLongValue);
                this.C = 1;
                if (b.emit(lE, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C3220z() {
        B<Long> b = I.b(1, 1, (ty0.a) null, 4, (Object) null);
        this._sheetHeight = b;
        this.sheetHeight = i.c(b);
        B<Boolean> b2 = I.b(1, 1, (ty0.a) null, 4, (Object) null);
        this._isExpanded = b2;
        this.isExpanded = i.c(b2);
        C<CommerceData> cA = T.a((Object) null);
        this._commerceData = cA;
        this.commerceData = i.d(cA);
        this.heightRegExpressionMap = new LinkedHashMap<>();
        B<Unit> b3 = I.b(1, 0, (ty0.a) null, 6, (Object) null);
        this._initEvent = b3;
        this.initEvent = i.c(b3);
    }

    public final void A2(String url) {
        Uri uri;
        if (url == null || (uri = Uri.parse(url)) == null || !o2(uri) || uri.isOpaque()) {
            return;
        }
        String queryParameter = uri.getQueryParameter("__h__");
        if (queryParameter == null && (queryParameter = h2(url)) == null) {
            return;
        }
        x2(queryParameter);
    }

    public void e2() {
        i2().clear();
    }

    public final Long f2(String str) {
        if (s.I(str, "%", false, 2, (Object) null)) {
            return r.w(StringsKt__StringsKt.W0(str, "%"));
        }
        return -1L;
    }

    public final Q<CommerceData> g2() {
        return this.commerceData;
    }

    public String h2(String url) {
        Object next;
        if (url != null && url.length() != 0) {
            Set<Map.Entry<String, String>> setEntrySet = i2().entrySet();
            Intrinsics.i(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Object key = ((Map.Entry) next).getKey();
                Intrinsics.i(key, "<get-key>(...)");
                if (new Regex((String) key).j(url)) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                return (String) entry.getValue();
            }
        }
        return null;
    }

    public LinkedHashMap<String, String> i2() {
        return this.heightRegExpressionMap;
    }

    public final G<Unit> j2() {
        return this.initEvent;
    }

    /* JADX INFO: renamed from: k2, reason: from getter */
    public final MiniWebBannerItem getMiniWebBannerItem() {
        return this.miniWebBannerItem;
    }

    public final G<Long> l2() {
        return this.sheetHeight;
    }

    public final void m2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    public final G<Boolean> n2() {
        return this.isExpanded;
    }

    public final boolean o2(Uri uri) {
        return c.c(uri);
    }

    public final void p2(String data, int initialInputChannelId, String initialReceiversInfo, String initialLinkifyId, String initialChatId) {
        Object objB;
        JSONArray jSONArray;
        Intrinsics.j(data, "data");
        try {
            Result.Companion companion = Result.D;
            JSONObject jSONObject = new JSONObject(data);
            Integer numC = e50.a.c(jSONObject, "input_channel_id");
            if (numC != null) {
                initialInputChannelId = numC.intValue();
            }
            int i = initialInputChannelId;
            String strE = e50.a.e(jSONObject, "inticker_id");
            String strE2 = e50.a.e(jSONObject, "receivers_info");
            if (strE2 != null) {
                try {
                    jSONArray = new JSONArray(strE2);
                } catch (JSONException unused) {
                    jSONArray = new JSONArray();
                }
            } else {
                jSONArray = new JSONArray(initialReceiversInfo);
            }
            ArrayList<Long> arrayListQ2 = q2(jSONArray);
            String strE3 = e50.a.e(jSONObject, "linkify_id");
            String str = strE3 != null ? strE3 : initialLinkifyId;
            String strE4 = e50.a.e(jSONObject, "chat_id");
            this._commerceData.setValue(new CommerceData(i, arrayListQ2, strE, str, strE4 != null ? strE4 : initialChatId));
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    public final ArrayList<Long> q2(JSONArray jsonArray) throws JSONException {
        ArrayList<Long> arrayList = new ArrayList<>();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jsonArray.getJSONObject(i);
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            Long lD = e50.a.d(jSONObject, "user_id");
            if (lD != null) {
                arrayList.add(lD);
            }
        }
        return arrayList;
    }

    public final void r2() {
        Long l = this.storedPortraitHeight;
        w2(Long.valueOf(l != null ? l.longValue() : -1L));
    }

    public final void s2(MiniWebBannerItem miniWebBannerItem) {
        this.miniWebBannerItem = miniWebBannerItem;
    }

    public final void t2(long height) {
        this.storedPortraitHeight = Long.valueOf(height);
    }

    public final void u2(boolean isExpanded) {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C3221b(isExpanded, null), 3, (Object) null);
    }

    public void v2(String input) {
        e2();
        if (input == null || input.length() == 0) {
            return;
        }
        try {
            Result.Companion companion = Result.D;
            JSONArray jSONArray = new JSONObject(input).getJSONArray("patterns");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.i(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    LinkedHashMap<String, String> linkedHashMapI2 = i2();
                    Object obj = jSONObject.get(next);
                    Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMapI2.put(next, (String) obj);
                }
            }
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final void w2(Number height) {
        Intrinsics.j(height, "height");
        x2(height + "%");
    }

    public final void x2(String heightString) {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C3222c(heightString, this, null), 3, (Object) null);
    }
}
