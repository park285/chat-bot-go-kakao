package ry0;

import Oy0.e;
import Oy0.l;
import Ry0.i;
import Ry0.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: renamed from: gs.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PostObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lgs/l;", "Lkotlinx/serialization/KSerializer;", "", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Z)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Boolean;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2551l implements KSerializer<Boolean> {
    public static final C2551l a = new C2551l();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = l.c("PostIntAsBoolean", e.f.a);
    public static final int c = 8;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(Decoder decoder) throws SerializationException {
        boolean zE;
        Intrinsics.j(decoder, "decoder");
        i iVar = decoder instanceof i ? (i) decoder : null;
        if (iVar == null) {
            throw new SerializationException("This serializer only works with Json format");
        }
        JsonPrimitive jsonPrimitiveQ = iVar.q();
        if (!(jsonPrimitiveQ instanceof JsonPrimitive)) {
            throw new SerializationException("Unexpected Json element type: " + jsonPrimitiveQ);
        }
        JsonPrimitive jsonPrimitive = jsonPrimitiveQ;
        if (k.f(jsonPrimitive) != null) {
            zE = k.e(jsonPrimitive);
        } else {
            if (k.l(jsonPrimitive) == null) {
                throw new SerializationException("Cannot deserialize PostIntAsBoolean from " + jsonPrimitiveQ);
            }
            zE = k.k(jsonPrimitive) == 1;
        }
        return Boolean.valueOf(zE);
    }

    public void c(Encoder encoder, boolean value) {
        Intrinsics.j(encoder, "encoder");
        encoder.q(value ? 1 : 0);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        c(encoder, ((Boolean) obj).booleanValue());
    }
}
