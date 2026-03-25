package xn;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: SafeUniversalListSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lxn/a;", "T", "Lkotlinx/serialization/KSerializer;", "", "elementSerializer", "<init>", "(Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/util/List;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Ljava/util/List;)V", "a", "Lkotlinx/serialization/KSerializer;", "listSerializer", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a<T> implements KSerializer<List<? extends T>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KSerializer<T> elementSerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final KSerializer<List<T>> listSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialDescriptor descriptor;

    public a(KSerializer<T> kSerializer) {
        Intrinsics.j(kSerializer, "elementSerializer");
        this.elementSerializer = kSerializer;
        KSerializer<List<T>> kSerializerU = Ny0.a.u(Ny0.a.h(kSerializer));
        this.listSerializer = kSerializerU;
        this.descriptor = Oy0.l.j(kSerializerU.getDescriptor());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<T> deserialize(Decoder decoder) throws SerializationException {
        Intrinsics.j(decoder, "decoder");
        try {
            Ry0.i iVar = decoder instanceof Ry0.i ? (Ry0.i) decoder : null;
            if (iVar != null) {
                JsonElement jsonElementQ = iVar.q();
                if (jsonElementQ instanceof JsonArray) {
                    return (List) iVar.getJson().d(this.listSerializer, jsonElementQ);
                }
                return null;
            }
            throw new SerializationException("Expected JsonDecoder, but got " + Reflection.c(decoder.getClass()).D());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, List<? extends T> value) {
        Intrinsics.j(encoder, "encoder");
        this.listSerializer.serialize(encoder, value);
    }

    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
