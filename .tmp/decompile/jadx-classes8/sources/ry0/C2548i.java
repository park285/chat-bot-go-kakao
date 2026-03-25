package ry0;

import Oy0.e;
import Oy0.l;
import Ry0.b;
import Ry0.e;
import Ry0.w;
import com.kakao.talk.moim.model.Emoticon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: gs.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PostObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lgs/i;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/moim/model/Emoticon;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "e", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/moim/model/Emoticon;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "c", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/moim/model/Emoticon;", "LRy0/b;", "b", "LRy0/b;", "json", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2548i implements KSerializer<Emoticon> {
    public static final C2548i a = new C2548i();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final b json = w.b((b) null, new Function1() { // from class: gs.h
        public final Object invoke(Object obj) {
            return C2548i.d((e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = l.c("PostContentEmoticonAsString", e.i.a);
    public static final int d = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.h(true);
        return Unit.a;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Emoticon deserialize(Decoder decoder) {
        Intrinsics.j(decoder, "decoder");
        return (Emoticon) json.c(Emoticon.Companion.serializer(), decoder.n());
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, Emoticon value) {
        Intrinsics.j(encoder, "encoder");
        Intrinsics.j(value, "value");
        encoder.t(json.b(Emoticon.Companion.serializer(), value));
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }
}
