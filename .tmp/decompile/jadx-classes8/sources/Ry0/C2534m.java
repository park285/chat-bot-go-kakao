package Ry0;

import My0.c;
import Ry0.D;
import Ry0.b;
import Ry0.e;
import Ry0.k;
import Ry0.w;
import cn.EnumC1821a;
import com.google.common.collect.K;
import com.kakao.talk.bubble.exception.UnsupportedVersionException;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusArticleListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusItemList;
import com.kakao.talk.bubble.plusleverage.model.component.PlusProfile;
import com.kakao.talk.bubble.plusleverage.model.component.PlusSocial;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCommerceContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusListContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusNotiContent;
import com.kakao.talk.log.noncrash.IllegalAttachmentException;
import com.kakao.talk.log.noncrash.OmittedAttachmentException;
import en.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import pa.r;
import r50.j;
import ry0.C1072I;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: gn.m, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: PlusLeverageUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\"\b\b\u0000\u0010\t*\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\"\b\b\u0000\u0010\t*\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u0018\u001a\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u001e¢\u0006\u0004\b \u0010!\u001a\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&\"\"\u0010,\u001a\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0002\"\u0004\b*\u0010+¨\u0006-"}, d2 = {"LRy0/b;", "m", "()LRy0/b;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "leverageInfo", "", "f", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)Z", "Len/d;", "T", "", "itemList", "p", "(Ljava/util/List;)Ljava/util/List;", "o", "", "attachment", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "l", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "type", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "content", "h", "(Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;)Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "k", "i", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "j", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "Lcn/a;", "", "n", "(Ljava/lang/String;Lcn/a;)V", "", "d", "(Ljava/lang/String;)J", "e", "(Ljava/lang/String;)Ljava/lang/String;", "a", "LRy0/b;", "getJson", "setJson", "(LRy0/b;)V", "json", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class C2534m {
    public static b a = w.b((b) null, new Function1() { // from class: gn.j
        public final Object invoke(Object obj) {
            return C2534m.g((e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: gn.m$a */
    /* JADX INFO: compiled from: PlusLeverageUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC1821a.values().length];
            try {
                iArr[EnumC1821a.OMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final long d(String str) {
        JsonObject jsonObjectA;
        JsonElement a2;
        try {
            PlusLeverageInfo plusLeverageInfoD = ((PlusLeverageAttachment) m().c(PlusLeverageAttachment.INSTANCE.serializer(), str)).getLeverageInfo();
            if (plusLeverageInfoD == null || (a2 = plusLeverageInfoD.getA()) == null || (jsonObjectA = k.o(a2)) == null) {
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

    public static final String e(String str) {
        JsonObject jsonObjectA;
        StringBuilder sb = new StringBuilder();
        try {
            PlusLeverageAttachment plusLeverageAttachment = (PlusLeverageAttachment) m().c(PlusLeverageAttachment.INSTANCE.serializer(), str);
            PlusLeverageInfo plusLeverageInfoD = plusLeverageAttachment.getLeverageInfo();
            if (plusLeverageInfoD != null && !plusLeverageInfoD.R()) {
                String subType = plusLeverageInfoD.getSubType();
                if (subType == null || StringsKt__StringsKt.z0(subType)) {
                    sb.append("[TP]");
                }
                String message = plusLeverageInfoD.getMessage();
                if (message == null || StringsKt__StringsKt.z0(message)) {
                    sb.append("[ME]");
                }
                String serviceId = plusLeverageInfoD.getServiceId();
                if (serviceId == null || StringsKt__StringsKt.z0(serviceId)) {
                    sb.append("[SID]");
                }
                String docId = plusLeverageInfoD.getDocId();
                if (docId == null || StringsKt__StringsKt.z0(docId)) {
                    sb.append("[DID]");
                }
            }
            PlusContent plusContentC = plusLeverageAttachment.getContent();
            if (plusContentC != null && !plusContentC.e()) {
                try {
                    b bVarM = m();
                    bVarM.a();
                    JsonElement jsonElement = (JsonElement) ((JsonObject) bVarM.c(JsonObject.Companion.serializer(), str)).get("C");
                    if (jsonElement == null || (jsonObjectA = k.o(jsonElement)) == null) {
                        jsonObjectA = new D().a();
                    }
                    sb.append("[S:" + jsonObjectA.toString().length() + "]");
                } catch (SerializationException unused) {
                }
                if (plusContentC instanceof PlusFeedContent) {
                    PlusTextItem plusTextItemZ = ((PlusFeedContent) plusContentC).getTextItem();
                    if (plusTextItemZ == null || !plusTextItemZ.isValid()) {
                        sb.append("[TI]");
                    }
                    List<PlusThumbnailListItem> listB = ((PlusFeedContent) plusContentC).B();
                    if (listB == null || listB.isEmpty()) {
                        sb.append("[THL]");
                    }
                    List<PlusItemList> listS = ((PlusFeedContent) plusContentC).s();
                    if (listS == null || listS.isEmpty()) {
                        sb.append("[ITL]");
                    }
                    PlusHeader plusHeaderQ = ((PlusFeedContent) plusContentC).getHeader();
                    if (plusHeaderQ == null || !plusHeaderQ.isValid()) {
                        sb.append("[HD]");
                    }
                    PlusProfile plusProfileW = ((PlusFeedContent) plusContentC).getProfile();
                    if (plusProfileW == null || !plusProfileW.isValid()) {
                        sb.append("[PR]");
                    }
                    PlusSocial plusSocialX = ((PlusFeedContent) plusContentC).getSocial();
                    if (plusSocialX == null || !plusSocialX.isValid()) {
                        sb.append("[SO]");
                    }
                } else if (plusContentC instanceof PlusListContent) {
                    PlusHeader header = ((PlusListContent) plusContentC).getHeader();
                    if (header == null || !header.isValid()) {
                        sb.append("[HD]");
                    }
                    List<PlusArticleListItem> listM = ((PlusListContent) plusContentC).m();
                    if (listM == null || listM.isEmpty()) {
                        sb.append("[ITL]");
                    }
                } else if (plusContentC instanceof PlusCommerceContent) {
                    PlusTextItem plusTextItemR = ((PlusCommerceContent) plusContentC).getTextItem();
                    if (plusTextItemR == null || !plusTextItemR.isValid()) {
                        sb.append("[TI]");
                    }
                    List<PlusThumbnailListItem> listT = ((PlusCommerceContent) plusContentC).t();
                    if (listT == null || listT.isEmpty()) {
                        sb.append("[THL]");
                    }
                } else if (plusContentC instanceof PlusCarouselContent) {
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

    public static final boolean f(PlusLeverageInfo plusLeverageInfo) {
        Object objB;
        Intrinsics.j(plusLeverageInfo, "leverageInfo");
        KotlinVersion kotlinVersionA = C1072I.a("26.2.1");
        try {
            Result.Companion companion = Result.D;
            String clientVersion = plusLeverageInfo.getClientVersion();
            objB = Result.b(clientVersion != null ? C1072I.a(clientVersion) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion = (KotlinVersion) (Result.g(objB) ? null : objB);
        return kotlinVersion == null || kotlinVersionA.a(kotlinVersion) >= 0;
    }

    public static final Unit g(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        kotlinx.serialization.modules.e eVar2 = new kotlinx.serialization.modules.e();
        kotlinx.serialization.modules.b bVar = new kotlinx.serialization.modules.b(Reflection.c(PlusContent.class), (KSerializer) null);
        bVar.c(Reflection.c(PlusFeedContent.class), PlusFeedContent.INSTANCE.serializer());
        bVar.c(Reflection.c(PlusListContent.class), PlusListContent.INSTANCE.serializer());
        bVar.c(Reflection.c(PlusNotiContent.class), PlusNotiContent.INSTANCE.serializer());
        bVar.a(eVar2);
        eVar.n(eVar2.h());
        eVar.j(true);
        eVar.g(true);
        eVar.k(true);
        return Unit.a;
    }

    public static final PlusLeverageAttachment h(String str, PlusLeverageInfo plusLeverageInfo, PlusContent plusContent) {
        Intrinsics.j(str, "type");
        Intrinsics.j(plusLeverageInfo, "leverageInfo");
        return new PlusLeverageAttachment(plusLeverageInfo.a(str), plusContent, null, null, null, 28, null);
    }

    public static final PlusLeverageAttachment i() {
        return new PlusLeverageAttachment(j(), null, null, null, null, 30, null);
    }

    public static final PlusLeverageInfo j() {
        return new PlusLeverageInfo(null, "", "", null, null, "", null, null, null, null, "6.0.0", "5.9.8", "2.5.1", "2.2.0", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -15399, 1, null);
    }

    public static final PlusLeverageAttachment k(String str, PlusLeverageInfo plusLeverageInfo, PlusContent plusContent) {
        Intrinsics.j(str, "type");
        Intrinsics.j(plusLeverageInfo, "leverageInfo");
        return new PlusLeverageAttachment(plusLeverageInfo.b(str), plusContent, null, null, null, 28, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.IllegalAttachmentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.OmittedAttachmentException */
    public static final PlusLeverageAttachment l(String str) throws IllegalAttachmentException {
        PlusLeverageAttachment plusLeverageAttachmentI;
        Exception e;
        PlusLeverageAttachment plusLeverageAttachmentI2 = i();
        try {
            b bVarM = m();
            c cVarSerializer = PlusLeverageAttachment.INSTANCE.serializer();
            Intrinsics.g(str);
            plusLeverageAttachmentI = (PlusLeverageAttachment) bVarM.c(cVarSerializer, str);
            try {
                plusLeverageAttachmentI.a();
                plusLeverageAttachmentI.g();
                return plusLeverageAttachmentI;
            } catch (OmittedAttachmentException unused) {
                plusLeverageAttachmentI2 = plusLeverageAttachmentI;
                PlusLeverageInfo plusLeverageInfoD = plusLeverageAttachmentI2.getLeverageInfo();
                if (plusLeverageInfoD != null) {
                    plusLeverageInfoD.Y(EnumC1821a.OMIT.getType());
                }
                if (str != null && !StringsKt__StringsKt.z0(str)) {
                    n(str, EnumC1821a.OMIT);
                }
                return plusLeverageAttachmentI2;
            } catch (UnsupportedVersionException unused2) {
                plusLeverageAttachmentI2 = plusLeverageAttachmentI;
                PlusLeverageInfo plusLeverageInfoD2 = plusLeverageAttachmentI2.getLeverageInfo();
                if (plusLeverageInfoD2 != null) {
                    plusLeverageInfoD2.Y(EnumC1821a.UPDATE.getType());
                }
                return plusLeverageAttachmentI2;
            } catch (Exception e2) {
                e = e2;
                boolean z = e instanceof SerializationException;
                if (!(e instanceof IllegalAttachmentException)) {
                    plusLeverageAttachmentI = i();
                }
                PlusLeverageInfo plusLeverageInfoD3 = plusLeverageAttachmentI.getLeverageInfo();
                if (plusLeverageInfoD3 != null) {
                    plusLeverageInfoD3.Y(EnumC1821a.ILLEGAL.getType());
                }
                if (str == null || StringsKt__StringsKt.z0(str)) {
                    return plusLeverageAttachmentI;
                }
                n(str, EnumC1821a.ILLEGAL);
                return plusLeverageAttachmentI;
            }
        } catch (UnsupportedVersionException unused3) {
        } catch (OmittedAttachmentException unused4) {
        } catch (Exception e3) {
            plusLeverageAttachmentI = plusLeverageAttachmentI2;
            e = e3;
        }
    }

    public static final b m() {
        return a;
    }

    public static final void n(String str, EnumC1821a enumC1821a) {
        String message;
        JsonObject jsonObjectO;
        Intrinsics.j(str, "attachment");
        Intrinsics.j(enumC1821a, "type");
        try {
            JsonElement jsonElementH = b.d.h(str);
            message = (jsonElementH == null || (jsonObjectO = k.o(jsonElementH)) == null || !jsonObjectO.containsKey("P")) ? null : String.valueOf(jsonObjectO.get("P"));
        } catch (Exception e) {
            message = e.getMessage();
        }
        if (System.currentTimeMillis() - d(str) < 604800000) {
            InterfaceC1569i.a.a(C1560c.a, a.a[enumC1821a.ordinal()] == 1 ? new OmittedAttachmentException(Op.c.PlusLeverage.getValue(), message, e(str)) : new IllegalAttachmentException(Op.c.PlusLeverage.getValue(), message), null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends d> List<T> o(List<? extends T> list) {
        if (list == 0) {
            return null;
        }
        List<? extends T> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!((d) it.next()).isValid()) {
                    return null;
                }
            }
        }
        return list;
    }

    public static final <T extends d> List<T> p(List<? extends T> list) {
        if (list == null) {
            return null;
        }
        final Function1 function1 = new Function1() { // from class: gn.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2534m.q((d) obj));
            }
        };
        return K.i(com.google.common.collect.k.b(list, new r() { // from class: gn.l
            public final boolean apply(Object obj) {
                return C2534m.r(function1, obj);
            }
        }));
    }

    public static final boolean q(d dVar) {
        return dVar != null && dVar.isValid();
    }

    public static final boolean r(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }
}
