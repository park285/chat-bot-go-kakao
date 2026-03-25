package Ry0;

import My0.c;
import Ry0.D;
import Ry0.b;
import Ry0.e;
import Ry0.k;
import Ry0.w;
import com.google.common.collect.K;
import com.kakao.talk.bubble.exception.UnsupportedVersionException;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import com.kakao.talk.bubble.leverage.model.component.ArticleListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.ItemList;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Profile;
import com.kakao.talk.bubble.leverage.model.component.Social;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import com.kakao.talk.bubble.leverage.model.content.CarouselContent;
import com.kakao.talk.bubble.leverage.model.content.CommerceContent;
import com.kakao.talk.bubble.leverage.model.content.FeedContent;
import com.kakao.talk.bubble.leverage.model.content.ListContent;
import com.kakao.talk.bubble.leverage.model.content.NotiContent;
import com.kakao.talk.log.noncrash.IllegalAttachmentException;
import com.kakao.talk.log.noncrash.OmittedAttachmentException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import pa.r;
import r50.j;
import ry0.C1072I;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: Vm.q, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: LeverageUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\"\b\b\u0000\u0010\t*\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001e\u001a\r\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020!¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u0017\u001a\u0017\u0010'\u001a\u00020&2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0017\"\"\u0010/\u001a\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0002\"\u0004\b-\u0010.¨\u00060"}, d2 = {"LRy0/b;", "q", "()LRy0/b;", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "leverageInfo", "", "k", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;)Z", "LTm/b;", "T", "", "itemList", "y", "(Ljava/util/List;)Ljava/util/List;", "", "attachment", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "p", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "referrer", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "j", "(Ljava/lang/String;)Ljava/lang/String;", "type", "Lcom/kakao/talk/bubble/leverage/model/Content;", "content", "m", "(Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;Lcom/kakao/talk/bubble/leverage/model/Content;)Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "n", "()Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "o", "()Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "LRm/a;", "", "s", "(Ljava/lang/String;LRm/a;)V", "r", "", "h", "(Ljava/lang/String;)J", "i", "a", "LRy0/b;", "getJson", "setJson", "(LRy0/b;)V", "json", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class C1118q {
    public static b a = w.b((b) null, new Function1() { // from class: Vm.j
        public final Object invoke(Object obj) {
            return C1118q.l((e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: Vm.q$a */
    /* JADX INFO: compiled from: LeverageUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Rm.a.values().length];
            try {
                iArr[Rm.a.OMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final boolean A(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final long h(String str) {
        JsonObject jsonObjectA;
        JsonElement a2;
        try {
            LeverageInfo leverageInfoD = ((LeverageAttachment) q().c(LeverageAttachment.INSTANCE.serializer(), str)).getLeverageInfo();
            if (leverageInfoD == null || (a2 = leverageInfoD.getA()) == null || (jsonObjectA = k.o(a2)) == null) {
                jsonObjectA = new D().a();
            }
            if (jsonObjectA.containsKey("createdAt")) {
                return j.d(jsonObjectA.get("createdAt"), System.currentTimeMillis());
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static final String i(String str) {
        JsonObject jsonObjectA;
        StringBuilder sb = new StringBuilder();
        try {
            LeverageAttachment leverageAttachment = (LeverageAttachment) q().c(LeverageAttachment.INSTANCE.serializer(), str);
            LeverageInfo leverageInfoD = leverageAttachment.getLeverageInfo();
            if (leverageInfoD != null && !leverageInfoD.T()) {
                String subType = leverageInfoD.getSubType();
                if (subType == null || StringsKt__StringsKt.z0(subType)) {
                    sb.append("[TP]");
                }
                String message = leverageInfoD.getMessage();
                if (message == null || StringsKt__StringsKt.z0(message)) {
                    sb.append("[ME]");
                }
                String serviceId = leverageInfoD.getServiceId();
                if (serviceId == null || StringsKt__StringsKt.z0(serviceId)) {
                    sb.append("[SID]");
                }
                String docId = leverageInfoD.getDocId();
                if (docId == null || StringsKt__StringsKt.z0(docId)) {
                    sb.append("[DID]");
                }
            }
            Content contentC = leverageAttachment.getContent();
            if (contentC != null && !contentC.e()) {
                try {
                    b bVarQ = q();
                    bVarQ.a();
                    JsonElement jsonElement = (JsonElement) ((JsonObject) bVarQ.c(JsonObject.Companion.serializer(), str)).get("C");
                    if (jsonElement == null || (jsonObjectA = k.o(jsonElement)) == null) {
                        jsonObjectA = new D().a();
                    }
                    sb.append("[S:" + jsonObjectA.toString().length() + "]");
                } catch (Exception unused) {
                }
                if (contentC instanceof FeedContent) {
                    TextItem textItemY = ((FeedContent) contentC).getTextItem();
                    if (textItemY == null || !textItemY.isValid()) {
                        sb.append("[TI]");
                    }
                    List<ThumbnailListItem> listA = ((FeedContent) contentC).A();
                    if (listA == null || listA.isEmpty()) {
                        sb.append("[THL]");
                    }
                    List<ItemList> listS = ((FeedContent) contentC).s();
                    if (listS == null || listS.isEmpty()) {
                        sb.append("[ITL]");
                    }
                    Header headerQ = ((FeedContent) contentC).getHeader();
                    if (headerQ == null || !headerQ.f()) {
                        sb.append("[HD]");
                    }
                    Profile profileV = ((FeedContent) contentC).getProfile();
                    if (profileV == null || !profileV.isValid()) {
                        sb.append("[PR]");
                    }
                    Social socialW = ((FeedContent) contentC).getSocial();
                    if (socialW == null || !socialW.isValid()) {
                        sb.append("[SO]");
                    }
                } else if (contentC instanceof ListContent) {
                    Header header = ((ListContent) contentC).getHeader();
                    if (header == null || !header.f()) {
                        sb.append("[HD]");
                    }
                    List<ArticleListItem> listM = ((ListContent) contentC).m();
                    if (listM == null || listM.isEmpty()) {
                        sb.append("[ITL]");
                    }
                } else if (contentC instanceof CommerceContent) {
                    TextItem textItemR = ((CommerceContent) contentC).getTextItem();
                    if (textItemR == null || !textItemR.isValid()) {
                        sb.append("[TI]");
                    }
                    List<ThumbnailListItem> listT = ((CommerceContent) contentC).t();
                    if (listT == null || listT.isEmpty()) {
                        sb.append("[THL]");
                    }
                } else if (contentC instanceof CarouselContent) {
                    sb.append("[CIL]");
                }
            }
            String string = sb.toString();
            Intrinsics.i(string, "toString(...)");
            return string;
        } catch (Exception unused2) {
            String string2 = sb.toString();
            Intrinsics.i(string2, "toString(...)");
            return string2;
        }
    }

    public static final String j(String str) {
        JsonObject jsonObjectA;
        JsonObject jsonObjectA2;
        JsonPrimitive jsonPrimitiveP;
        String strG;
        if (str != null) {
            b bVarQ = q();
            bVarQ.a();
            jsonObjectA = (JsonObject) bVarQ.c(JsonObject.Companion.serializer(), str);
        } else {
            jsonObjectA = new D().a();
        }
        JsonElement jsonElement = (JsonElement) jsonObjectA.get("P");
        if (jsonElement == null || (jsonObjectA2 = k.o(jsonElement)) == null) {
            jsonObjectA2 = new D().a();
        }
        JsonElement jsonElement2 = (JsonElement) jsonObjectA2.get("ME");
        return (jsonElement2 == null || (jsonPrimitiveP = k.p(jsonElement2)) == null || (strG = k.g(jsonPrimitiveP)) == null) ? "" : strG;
    }

    public static final boolean k(LeverageInfo leverageInfo) {
        Object objB;
        Intrinsics.j(leverageInfo, "leverageInfo");
        KotlinVersion kotlinVersionA = C1072I.a("26.2.1");
        try {
            Result.Companion companion = Result.D;
            String clientVersion = leverageInfo.getClientVersion();
            objB = Result.b(clientVersion != null ? C1072I.a(clientVersion) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion = (KotlinVersion) (Result.g(objB) ? null : objB);
        return kotlinVersion == null || kotlinVersionA.a(kotlinVersion) >= 0;
    }

    public static final Unit l(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        kotlinx.serialization.modules.e eVar2 = new kotlinx.serialization.modules.e();
        kotlinx.serialization.modules.b bVar = new kotlinx.serialization.modules.b(Reflection.c(Content.class), (KSerializer) null);
        bVar.c(Reflection.c(FeedContent.class), FeedContent.INSTANCE.serializer());
        bVar.c(Reflection.c(ListContent.class), ListContent.INSTANCE.serializer());
        bVar.c(Reflection.c(NotiContent.class), NotiContent.INSTANCE.serializer());
        bVar.a(eVar2);
        eVar.n(eVar2.h());
        eVar.j(true);
        eVar.g(true);
        eVar.k(true);
        return Unit.a;
    }

    public static final LeverageAttachment m(String str, LeverageInfo leverageInfo, Content content) {
        Intrinsics.j(str, "type");
        Intrinsics.j(leverageInfo, "leverageInfo");
        Intrinsics.j(content, "content");
        return new LeverageAttachment(leverageInfo.a(str), content, null, null, null, 28, null);
    }

    public static final LeverageAttachment n() {
        return new LeverageAttachment(o(), null, null, null, null, 30, null);
    }

    public static final LeverageInfo o() {
        return new LeverageInfo(null, "", "", null, null, "", null, null, null, null, "6.0.0", "5.9.8", "2.5.1", "2.2.0", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -15399, 7, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.IllegalAttachmentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.OmittedAttachmentException */
    public static final LeverageAttachment p(String str) throws IllegalAttachmentException {
        LeverageAttachment leverageAttachmentN;
        Exception e;
        LeverageAttachment leverageAttachmentN2 = n();
        try {
            b bVarQ = q();
            c cVarSerializer = LeverageAttachment.INSTANCE.serializer();
            Intrinsics.g(str);
            leverageAttachmentN = (LeverageAttachment) bVarQ.c(cVarSerializer, str);
            try {
                leverageAttachmentN.a();
                leverageAttachmentN.g();
                return leverageAttachmentN;
            } catch (OmittedAttachmentException unused) {
                leverageAttachmentN2 = leverageAttachmentN;
                LeverageInfo leverageInfoD = leverageAttachmentN2.getLeverageInfo();
                if (leverageInfoD != null) {
                    leverageInfoD.Y(Rm.a.OMIT.getType());
                }
                if (str != null && !StringsKt__StringsKt.z0(str)) {
                    s(str, Rm.a.OMIT);
                }
                return leverageAttachmentN2;
            } catch (UnsupportedVersionException unused2) {
                leverageAttachmentN2 = leverageAttachmentN;
                LeverageInfo leverageInfoD2 = leverageAttachmentN2.getLeverageInfo();
                if (leverageInfoD2 != null) {
                    leverageInfoD2.Y(Rm.a.UPDATE.getType());
                }
                return leverageAttachmentN2;
            } catch (Exception e2) {
                e = e2;
                if (e instanceof SerializationException) {
                    e.getMessage();
                }
                if (!(e instanceof IllegalAttachmentException)) {
                    leverageAttachmentN = n();
                }
                LeverageInfo leverageInfoD3 = leverageAttachmentN.getLeverageInfo();
                if (leverageInfoD3 != null) {
                    leverageInfoD3.Y(Rm.a.ILLEGAL.getType());
                }
                if (str == null || StringsKt__StringsKt.z0(str)) {
                    return leverageAttachmentN;
                }
                s(str, Rm.a.ILLEGAL);
                return leverageAttachmentN;
            }
        } catch (UnsupportedVersionException unused3) {
        } catch (Exception e3) {
            leverageAttachmentN = leverageAttachmentN2;
            e = e3;
        } catch (OmittedAttachmentException unused4) {
        }
    }

    public static final b q() {
        return a;
    }

    public static final String r(String str) {
        String lca;
        Intrinsics.j(str, "attachment");
        try {
            Result.Companion companion = Result.D;
            LeverageInfo leverageInfoD = p(str).getLeverageInfo();
            if (leverageInfoD == null || !leverageInfoD.H()) {
                return null;
            }
            Link link = leverageInfoD.getLink();
            if (link != null && (lca = link.getLca()) != null) {
                if (StringsKt__StringsKt.z0(lca)) {
                    lca = null;
                }
                if (lca != null) {
                    return lca;
                }
            }
            Link link2 = leverageInfoD.getLink();
            if (link2 != null) {
                return link2.getLmo();
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Object objB = Result.b(ResultKt.a(th));
            return (String) (Result.g(objB) ? null : objB);
        }
    }

    public static final void s(String str, Rm.a aVar) {
        String message;
        JsonObject jsonObjectO;
        Intrinsics.j(str, "attachment");
        Intrinsics.j(aVar, "type");
        try {
            JsonElement jsonElementH = b.d.h(str);
            message = (jsonElementH == null || (jsonObjectO = k.o(jsonElementH)) == null || !jsonObjectO.containsKey("P")) ? null : String.valueOf(jsonObjectO.get("P"));
        } catch (Exception e) {
            message = e.getMessage();
        }
        if (System.currentTimeMillis() - h(str) < 604800000) {
            InterfaceC1569i.a.a(C1560c.a, a.a[aVar.ordinal()] == 1 ? new OmittedAttachmentException(Op.c.Leverage.getValue(), message, i(str)) : new IllegalAttachmentException(Op.c.Leverage.getValue(), message), null, 2, null);
        }
    }

    public static final String t(String str, String str2) {
        JsonObject jsonObjectA;
        JsonObject jsonObjectA2;
        Intrinsics.j(str2, "referrer");
        if (str != null) {
            b bVarQ = q();
            bVarQ.a();
            jsonObjectA = (JsonObject) bVarQ.c(JsonObject.Companion.serializer(), str);
        } else {
            jsonObjectA = new D().a();
        }
        JsonElement jsonElement = (JsonElement) jsonObjectA.get("P");
        if (jsonElement == null || (jsonObjectA2 = k.o(jsonElement)) == null) {
            jsonObjectA2 = new D().a();
        }
        final D d = new D();
        final Function2 function2 = new Function2() { // from class: Vm.m
            public final Object invoke(Object obj, Object obj2) {
                return C1118q.u(d, (String) obj, (JsonElement) obj2);
            }
        };
        jsonObjectA2.forEach(new BiConsumer() { // from class: Vm.n
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                C1118q.v(function2, obj, obj2);
            }
        });
        d.b("RF", k.c(str2));
        JsonObject jsonObjectA3 = d.a();
        final D d2 = new D();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : jsonObjectA.entrySet()) {
            if (!Intrinsics.e((String) entry.getKey(), "P")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        final Function2 function22 = new Function2() { // from class: Vm.o
            public final Object invoke(Object obj, Object obj2) {
                return C1118q.w(d2, (String) obj, (JsonElement) obj2);
            }
        };
        linkedHashMap.forEach(new BiConsumer() { // from class: Vm.p
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                C1118q.x(function22, obj, obj2);
            }
        });
        d2.b("P", jsonObjectA3);
        return d2.a().toString();
    }

    public static final Unit u(D d, String str, JsonElement jsonElement) {
        Intrinsics.j(str, "key");
        Intrinsics.j(jsonElement, "value");
        d.b(str, jsonElement);
        return Unit.a;
    }

    public static final void v(Function2 function2, Object obj, Object obj2) {
        function2.invoke(obj, obj2);
    }

    public static final Unit w(D d, String str, JsonElement jsonElement) {
        Intrinsics.j(str, "key");
        Intrinsics.j(jsonElement, "value");
        d.b(str, jsonElement);
        return Unit.a;
    }

    public static final void x(Function2 function2, Object obj, Object obj2) {
        function2.invoke(obj, obj2);
    }

    public static final <T extends Tm.b> List<T> y(List<? extends T> list) {
        if (list == null) {
            return null;
        }
        final Function1 function1 = new Function1() { // from class: Vm.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C1118q.z((Tm.b) obj));
            }
        };
        return K.i(com.google.common.collect.k.b(list, new r() { // from class: Vm.l
            public final boolean apply(Object obj) {
                return C1118q.A(function1, obj);
            }
        }));
    }

    public static final boolean z(Tm.b bVar) {
        if (bVar != null) {
            return bVar.isValid();
        }
        return false;
    }
}
