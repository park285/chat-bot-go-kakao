package Ry0;

import Oy0.a;
import Oy0.l;
import Ry0.D;
import Ry0.t;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusKakaoLinkInfo;
import com.kakao.talk.bubble.plusleverage.model.content.calendar.PlusCalendarContent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: renamed from: gn.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusLeverageAttachmentSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lgn/i;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "d", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "e", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "b", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2530i implements KSerializer<PlusLeverageAttachment> {
    public static final C2530i a = new C2530i();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = l.d("PlusLeverageAttachment", new SerialDescriptor[0], new Function1() { // from class: gn.h
        public final Object invoke(Object obj) {
            return C2530i.c((a) obj);
        }
    });
    public static final int c = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(a aVar) {
        Intrinsics.j(aVar, "$this$buildClassSerialDescriptor");
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a7  */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment deserialize(kotlinx.serialization.encoding.Decoder r40) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ry0.C2530i.deserialize(kotlinx.serialization.encoding.Decoder):com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment");
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, PlusLeverageAttachment value) {
        Intrinsics.j(encoder, "encoder");
        Intrinsics.j(value, "value");
        D d = new D();
        PlusLeverageInfo leverageInfo = value.getLeverageInfo();
        if (leverageInfo != null) {
            d.b("P", C2534m.m().e(PlusLeverageInfo.INSTANCE.serializer(), leverageInfo));
        }
        PlusKakaoLinkInfo link = value.getLink();
        if (link != null) {
            d.b("K", C2534m.m().e(PlusKakaoLinkInfo.INSTANCE.serializer(), link));
        }
        JsonNull mwk = value.getMwk();
        if (mwk == null) {
            mwk = JsonNull.INSTANCE;
        }
        d.b("MWK", mwk);
        PlusCalendarContent cal = value.getCal();
        if (cal != null) {
            d.b("CAL", C2534m.m().e(PlusCalendarContent.INSTANCE.serializer(), cal));
        }
        PlusContent content = value.getContent();
        if (content != null) {
            d.b("C", C2534m.m().e(PlusContent.INSTANCE.serializer(), content));
        }
        ((t) encoder).p(d.a());
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }
}
