package Ho;

import Oy0.e;
import Oy0.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: ChatSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LHo/a;", "Lkotlinx/serialization/KSerializer;", "", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Z)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Boolean;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements KSerializer<Boolean> {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = l.c("KBoolean", e.a.a);
    public static final int c = 8;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean deserialize(kotlinx.serialization.encoding.Decoder r3) {
        /*
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.Intrinsics.j(r3, r2)
            boolean r2 = r3 instanceof Ry0.i
            r0 = 0
            if (r2 == 0) goto Ld
            Ry0.i r3 = (Ry0.i) r3
            goto Le
        Ld:
            r3 = r0
        Le:
            if (r3 == 0) goto L79
            kotlinx.serialization.json.JsonElement r2 = r3.q()
            boolean r3 = r2 instanceof kotlinx.serialization.json.JsonPrimitive
            if (r3 == 0) goto L1b
            r0 = r2
            kotlinx.serialization.json.JsonPrimitive r0 = (kotlinx.serialization.json.JsonPrimitive) r0
        L1b:
            if (r0 == 0) goto L5e
            java.lang.Boolean r2 = Ry0.k.f(r0)
            if (r2 == 0) goto L28
            boolean r2 = Ry0.k.e(r0)
            goto L59
        L28:
            java.lang.Integer r2 = Ry0.k.l(r0)
            r3 = 0
            if (r2 == 0) goto L3a
            int r2 = Ry0.k.k(r0)
            r0 = 1
            if (r2 != r0) goto L38
            r2 = r0
            goto L59
        L38:
            r2 = r3
            goto L59
        L3a:
            java.lang.String r2 = r0.a()
            int r2 = r2.length()
            if (r2 <= 0) goto L38
            java.lang.String r2 = r0.a()
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r3)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.i(r2, r3)
            java.lang.String r3 = "true"
            boolean r2 = kotlin.jvm.internal.Intrinsics.e(r2, r3)
        L59:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L5e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "BooleanKSerializer는 JsonPrimitive를 기대합니다. 실제: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L79:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "BooleanKSerializer는 Json 포맷에서만 사용 가능합니다."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Ho.a.deserialize(kotlinx.serialization.encoding.Decoder):java.lang.Boolean");
    }

    public void c(Encoder encoder, boolean value) {
        Intrinsics.j(encoder, "encoder");
        encoder.j(value);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        c(encoder, ((Boolean) obj).booleanValue());
    }
}
