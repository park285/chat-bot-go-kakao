package Ry0;

import My0.c;
import My0.p;
import Oy0.a;
import Oy0.e;
import Oy0.l;
import Ry0.D;
import Ry0.b;
import Ry0.e;
import Ry0.i;
import Ry0.k;
import Ry0.t;
import Ry0.w;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselHead;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCarouselTail;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCommerceContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusListContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusNotiContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusUnknownContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: renamed from: gn.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusCarouselContentSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lgn/e;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "h", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "k", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselContent;)V", "LRy0/b;", "b", "LRy0/b;", "getJson", "()LRy0/b;", "setJson", "(LRy0/b;)V", "json", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "c", "Lkotlin/Lazy;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2526e implements KSerializer<PlusCarouselContent> {
    public static final C2526e a = new C2526e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static b json = w.b((b) null, new Function1() { // from class: gn.a
        public final Object invoke(Object obj) {
            return C2526e.i((e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy descriptor = LazyKt__LazyJVMKt.b(new Function0() { // from class: gn.b
        public final Object invoke() {
            return C2526e.f();
        }
    });
    public static final int d = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor f() {
        return l.d("PlusCarouselContent", new SerialDescriptor[0], new Function1() { // from class: gn.c
            public final Object invoke(Object obj) {
                return C2526e.g((a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(a aVar) {
        Intrinsics.j(aVar, "$this$buildClassSerialDescriptor");
        a.b(aVar, "CTP", l.c("String", e.i.a), (List) null, false, 12, (Object) null);
        a.b(aVar, "CHD", PlusCarouselHead.INSTANCE.serializer().getDescriptor(), (List) null, true, 4, (Object) null);
        a.b(aVar, "CTA", PlusCarouselTail.INSTANCE.serializer().getDescriptor(), (List) null, true, 4, (Object) null);
        a.b(aVar, "CIL", Ny0.a.h(PlusCarouselChildContent.INSTANCE.serializer()).getDescriptor(), (List) null, false, 12, (Object) null);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        kotlinx.serialization.modules.e eVar2 = new kotlinx.serialization.modules.e();
        kotlinx.serialization.modules.b bVar = new kotlinx.serialization.modules.b(Reflection.c(PlusCarouselChildContent.class), (KSerializer) null);
        bVar.c(Reflection.c(PlusCommerceContent.class), PlusCommerceContent.INSTANCE.serializer());
        bVar.c(Reflection.c(PlusFeedContent.class), PlusFeedContent.INSTANCE.serializer());
        bVar.c(Reflection.c(PlusListContent.class), PlusListContent.INSTANCE.serializer());
        bVar.c(Reflection.c(PlusNotiContent.class), PlusNotiContent.INSTANCE.serializer());
        bVar.b(new Function1() { // from class: gn.d
            public final Object invoke(Object obj) {
                return C2526e.j((String) obj);
            }
        });
        bVar.a(eVar2);
        eVar.n(eVar2.h());
        eVar.j(true);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c j(String str) {
        return PlusUnknownContent.INSTANCE.serializer();
    }

    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) descriptor.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public PlusCarouselContent deserialize(Decoder decoder) throws SerializationException {
        JsonPrimitive jsonPrimitiveP;
        String strG;
        List listEmptyList;
        Intrinsics.j(decoder, "decoder");
        PlusCarouselTail plusCarouselTail = null;
        i iVar = decoder instanceof i ? (i) decoder : null;
        if (iVar == null) {
            throw new SerializationException("This serializer requires Json format");
        }
        JsonObject jsonObjectO = k.o(iVar.q());
        JsonElement jsonElement = (JsonElement) jsonObjectO.get("CTP");
        if (jsonElement == null || (jsonPrimitiveP = k.p(jsonElement)) == null || (strG = k.g(jsonPrimitiveP)) == null) {
            throw new SerializationException("'CTP' field is missing or invalid.");
        }
        JsonElement jsonElement2 = (JsonElement) jsonObjectO.get("CHD");
        PlusCarouselHead plusCarouselHead = (jsonElement2 == null || (jsonElement2 instanceof JsonNull)) ? null : (PlusCarouselHead) json.d(PlusCarouselHead.INSTANCE.serializer(), jsonElement2);
        JsonElement jsonElement3 = (JsonElement) jsonObjectO.get("CTA");
        if (jsonElement3 != null && !(jsonElement3 instanceof JsonNull)) {
            plusCarouselTail = (PlusCarouselTail) json.d(PlusCarouselTail.INSTANCE.serializer(), jsonElement3);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObjectO.get("CIL");
        if (jsonElement4 == null || (jsonElement4 instanceof JsonNull)) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            KSerializer<? extends PlusCarouselChildContent> kSerializerA = C2527f.a.a(strG);
            if (kSerializerA == null) {
                kSerializerA = PlusUnknownContent.INSTANCE.serializer();
            }
            try {
                listEmptyList = (List) json.d(Ny0.a.h(kSerializerA), jsonElement4);
            } catch (Exception e) {
                e.toString();
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        return new PlusCarouselContent(strG, plusCarouselHead, plusCarouselTail, listEmptyList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, PlusCarouselContent value) throws SerializationException {
        Intrinsics.j(encoder, "encoder");
        Intrinsics.j(value, "value");
        D d2 = new D();
        d2.b("CTP", k.c(value.getType()));
        PlusCarouselHead plusCarouselHeadO = value.getHeadParam();
        if (plusCarouselHeadO != null) {
            d2.b("CHD", json.e(PlusCarouselHead.INSTANCE.serializer(), plusCarouselHeadO));
        }
        PlusCarouselTail plusCarouselTailS = value.getTailParam();
        if (plusCarouselTailS != null) {
            d2.b("CTA", json.e(PlusCarouselTail.INSTANCE.serializer(), plusCarouselTailS));
        }
        List<PlusCarouselChildContent> listQ = value.q();
        if (listQ != null) {
            KSerializer<? extends PlusCarouselChildContent> kSerializerA = C2527f.a.a(value.getType());
            if (kSerializerA == null) {
                kSerializerA = PlusUnknownContent.INSTANCE.serializer();
            }
            p pVarH = Ny0.a.h(kSerializerA);
            Intrinsics.h(pVarH, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.collections.List<com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent>>");
            d2.b("CIL", json.e(pVarH, listQ));
        }
        JsonObject jsonObjectA = d2.a();
        t tVar = encoder instanceof t ? (t) encoder : null;
        if (tVar == null) {
            throw new SerializationException("This serializer requires Json format for serialization.");
        }
        tVar.p(jsonObjectA);
    }
}
