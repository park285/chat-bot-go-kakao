package Ry0;

import My0.c;
import Oy0.a;
import Oy0.e;
import Oy0.l;
import Ry0.D;
import Ry0.b;
import Ry0.e;
import Ry0.k;
import Ry0.t;
import Ry0.w;
import com.kakao.talk.bubble.leverage.model.component.CarouselHead;
import com.kakao.talk.bubble.leverage.model.component.CarouselTail;
import com.kakao.talk.bubble.leverage.model.content.CarouselChildContent;
import com.kakao.talk.bubble.leverage.model.content.CarouselContent;
import com.kakao.talk.bubble.leverage.model.content.CommerceContent;
import com.kakao.talk.bubble.leverage.model.content.FeedContent;
import com.kakao.talk.bubble.leverage.model.content.ListContent;
import com.kakao.talk.bubble.leverage.model.content.NotiContent;
import com.kakao.talk.bubble.leverage.model.content.UnknownContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: renamed from: Vm.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CarouselContentSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LVm/e;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "h", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "k", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/content/CarouselContent;)V", "LRy0/b;", "b", "LRy0/b;", "getJson", "()LRy0/b;", "setJson", "(LRy0/b;)V", "json", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "c", "Lkotlin/Lazy;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1106e implements KSerializer<CarouselContent> {
    public static final C1106e a = new C1106e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static b json = w.b((b) null, new Function1() { // from class: Vm.a
        public final Object invoke(Object obj) {
            return C1106e.i((e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy descriptor = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vm.b
        public final Object invoke() {
            return C1106e.f();
        }
    });
    public static final int d = 8;

    public static final SerialDescriptor f() {
        return l.d("CarouselContent", new SerialDescriptor[0], new Function1() { // from class: Vm.c
            public final Object invoke(Object obj) {
                return C1106e.g((a) obj);
            }
        });
    }

    public static final Unit g(a aVar) {
        Intrinsics.j(aVar, "$this$buildClassSerialDescriptor");
        a.b(aVar, "CTP", l.c("String", e.i.a), (List) null, false, 12, (Object) null);
        a.b(aVar, "CHD", Ny0.a.u(CarouselHead.INSTANCE.serializer()).getDescriptor(), (List) null, true, 4, (Object) null);
        a.b(aVar, "CTA", Ny0.a.u(CarouselTail.INSTANCE.serializer()).getDescriptor(), (List) null, true, 4, (Object) null);
        a.b(aVar, "CIL", Ny0.a.u(Ny0.a.h(CarouselChildContent.INSTANCE.serializer())).getDescriptor(), (List) null, false, 12, (Object) null);
        return Unit.a;
    }

    public static final Unit i(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        kotlinx.serialization.modules.e eVar2 = new kotlinx.serialization.modules.e();
        kotlinx.serialization.modules.b bVar = new kotlinx.serialization.modules.b(Reflection.c(CarouselChildContent.class), (KSerializer) null);
        bVar.c(Reflection.c(CommerceContent.class), CommerceContent.INSTANCE.serializer());
        bVar.c(Reflection.c(FeedContent.class), FeedContent.INSTANCE.serializer());
        bVar.c(Reflection.c(ListContent.class), ListContent.INSTANCE.serializer());
        bVar.c(Reflection.c(NotiContent.class), NotiContent.INSTANCE.serializer());
        bVar.b(new Function1() { // from class: Vm.d
            public final Object invoke(Object obj) {
                return C1106e.j((String) obj);
            }
        });
        bVar.a(eVar2);
        eVar.n(eVar2.h());
        eVar.j(true);
        return Unit.a;
    }

    public static final c j(String str) {
        return UnknownContent.INSTANCE.serializer();
    }

    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) descriptor.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.kakao.talk.bubble.leverage.model.content.CarouselContent deserialize(kotlinx.serialization.encoding.Decoder r6) throws kotlinx.serialization.SerializationException {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ry0.C1106e.deserialize(kotlinx.serialization.encoding.Decoder):com.kakao.talk.bubble.leverage.model.content.CarouselContent");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, CarouselContent value) throws SerializationException {
        Intrinsics.j(encoder, "encoder");
        Intrinsics.j(value, "value");
        D d2 = new D();
        d2.b("CTP", k.c(value.getType()));
        CarouselHead headParam = value.getHeadParam();
        if (headParam != null) {
            d2.b("CHD", json.e(Ny0.a.u(CarouselHead.INSTANCE.serializer()), headParam));
        }
        CarouselTail tailParam = value.getTailParam();
        if (tailParam != null) {
            d2.b("CTA", json.e(Ny0.a.u(CarouselTail.INSTANCE.serializer()), tailParam));
        }
        List<CarouselChildContent> listQ = value.q();
        if (listQ != null) {
            KSerializer kSerializerH = Ny0.a.h(C1107f.a.a(value.getType()));
            Intrinsics.h(kSerializerH, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.collections.List<com.kakao.talk.bubble.leverage.model.content.CarouselChildContent>>");
            d2.b("CIL", json.e(Ny0.a.u(kSerializerH), listQ));
        }
        JsonObject jsonObjectA = d2.a();
        t tVar = encoder instanceof t ? (t) encoder : null;
        if (tVar == null) {
            throw new SerializationException("This serializer requires Json format for serialization.");
        }
        tVar.p(jsonObjectA);
    }
}
