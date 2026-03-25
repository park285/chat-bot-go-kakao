package ry0;

import Ny0.a;
import Oy0.e;
import Oy0.l;
import Ry0.b;
import Ry0.e;
import Ry0.i;
import Ry0.w;
import com.kakao.talk.moim.model.PostContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: renamed from: gs.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PostObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lgs/g;", "Lkotlinx/serialization/KSerializer;", "", "Lcom/kakao/talk/moim/model/PostContent$Element;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "e", "(Lkotlinx/serialization/encoding/Encoder;Ljava/util/List;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "c", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/util/List;", "LRy0/b;", "b", "LRy0/b;", "json", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2546g implements KSerializer<List<? extends PostContent.Element>> {
    public static final C2546g a = new C2546g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final b json = w.b((b) null, new Function1() { // from class: gs.f
        public final Object invoke(Object obj) {
            return C2546g.d((e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = l.c("PostContentElementListAsString", e.i.a);
    public static final int d = 8;

    public static final Unit d(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.h(true);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<PostContent.Element> deserialize(Decoder decoder) throws SerializationException {
        Intrinsics.j(decoder, "decoder");
        i iVar = decoder instanceof i ? (i) decoder : null;
        if (iVar == null) {
            throw new SerializationException("This serializer only works with Json format");
        }
        JsonPrimitive jsonPrimitiveQ = iVar.q();
        if (jsonPrimitiveQ instanceof JsonPrimitive) {
            return (List) json.c(a.h(PostContent.Element.Companion.serializer()), jsonPrimitiveQ.a());
        }
        if (jsonPrimitiveQ instanceof JsonArray) {
            return (List) json.d(a.h(PostContent.Element.Companion.serializer()), jsonPrimitiveQ);
        }
        throw new SerializationException("Unexpected Json element type: " + jsonPrimitiveQ);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, List<? extends PostContent.Element> value) {
        Intrinsics.j(encoder, "encoder");
        Intrinsics.j(value, "value");
        encoder.t(json.b(a.h(PostContent.Element.Companion.serializer()), value));
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }
}
