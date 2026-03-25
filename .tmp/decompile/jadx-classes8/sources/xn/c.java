package xn;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SafeUniversalPrimitiveSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lxn/c;", "T", "Lkotlinx/serialization/KSerializer;", "LOy0/e;", "kind", "Lkotlin/Function1;", "", "parse", "Lkotlin/Function2;", "Lkotlinx/serialization/encoding/Encoder;", "", "encode", "<init>", "(LOy0/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "encoder", "value", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "a", "LOy0/e;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function2;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "d", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class c<T> implements KSerializer<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Oy0.e kind;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<String, T> parse;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function2<Encoder, T, Unit> encode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialDescriptor descriptor;

    /* JADX WARN: Multi-variable type inference failed */
    public c(Oy0.e eVar, Function1<? super String, ? extends T> function1, Function2<? super Encoder, ? super T, Unit> function2) {
        Intrinsics.j(eVar, "kind");
        Intrinsics.j(function1, "parse");
        Intrinsics.j(function2, "encode");
        this.kind = eVar;
        this.parse = function1;
        this.encode = function2;
        this.descriptor = Oy0.l.j(Oy0.l.c("SafePrimitive", eVar));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public T deserialize(Decoder decoder) throws SerializationException {
        Intrinsics.j(decoder, "decoder");
        try {
            Ry0.i iVar = decoder instanceof Ry0.i ? (Ry0.i) decoder : null;
            if (iVar == null) {
                throw new SerializationException("Expected JsonDecoder, but got " + Reflection.c(decoder.getClass()).D());
            }
            JsonPrimitive jsonPrimitiveQ = iVar.q();
            JsonPrimitive jsonPrimitive = jsonPrimitiveQ instanceof JsonPrimitive ? jsonPrimitiveQ : null;
            String strG = jsonPrimitive != null ? Ry0.k.g(jsonPrimitive) : null;
            if (strG != null) {
                if (StringsKt__StringsKt.z0(strG)) {
                    strG = null;
                }
                if (strG != null) {
                    return (T) this.parse.invoke(strG);
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    public void serialize(Encoder encoder, T value) {
        Intrinsics.j(encoder, "encoder");
        if (value == null) {
            encoder.y();
        } else {
            this.encode.invoke(encoder, value);
        }
    }
}
