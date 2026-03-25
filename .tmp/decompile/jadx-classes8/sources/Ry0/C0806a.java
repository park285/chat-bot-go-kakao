package Ry0;

import My0.p;
import Ny0.a;
import Oy0.l;
import Ry0.D;
import Ry0.k;
import Ry0.t;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkContent;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: Nm.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlimtalkAttachmentSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LNm/a;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0806a implements KSerializer<AlimtalkAttachment> {
    public static final C0806a a = new C0806a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = l.e("AlimtalkAttachment", new SerialDescriptor[0], (Function1) null, 4, (Object) null);
    public static final int c = 8;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment deserialize(kotlinx.serialization.encoding.Decoder r5) throws kotlinx.serialization.SerializationException {
        /*
            r4 = this;
            java.lang.String r4 = "decoder"
            kotlin.jvm.internal.Intrinsics.j(r5, r4)
            boolean r4 = r5 instanceof Ry0.i
            r0 = 0
            if (r4 == 0) goto Ld
            Ry0.i r5 = (Ry0.i) r5
            goto Le
        Ld:
            r5 = r0
        Le:
            if (r5 == 0) goto La9
            kotlinx.serialization.json.JsonElement r4 = r5.q()
            kotlinx.serialization.json.JsonObject r4 = Ry0.k.o(r4)
            java.lang.String r5 = "ka"
            java.lang.Object r5 = r4.get(r5)
            kotlinx.serialization.json.JsonElement r5 = (kotlinx.serialization.json.JsonElement) r5
            if (r5 == 0) goto L2d
            kotlinx.serialization.json.JsonPrimitive r5 = Ry0.k.p(r5)
            if (r5 == 0) goto L2d
            java.lang.String r5 = Ry0.k.g(r5)
            goto L2e
        L2d:
            r5 = r0
        L2e:
            java.lang.String r1 = "P"
            java.lang.Object r1 = r4.get(r1)
            kotlinx.serialization.json.JsonElement r1 = (kotlinx.serialization.json.JsonElement) r1
            if (r1 == 0) goto L57
            boolean r2 = r1 instanceof kotlinx.serialization.json.JsonNull
            if (r2 != 0) goto L3d
            goto L3e
        L3d:
            r1 = r0
        L3e:
            if (r1 == 0) goto L57
            Ry0.b r2 = Ry0.C0809d.d()
            com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo$Companion r3 = com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo.INSTANCE
            kotlinx.serialization.KSerializer r3 = r3.serializer()
            kotlinx.serialization.KSerializer r3 = Ny0.a.u(r3)
            My0.c r3 = (My0.c) r3
            java.lang.Object r1 = r2.d(r3, r1)
            com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo r1 = (com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo) r1
            goto L58
        L57:
            r1 = r0
        L58:
            kotlin.Result$Companion r2 = kotlin.Result.D     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = "C"
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L73
            kotlinx.serialization.json.JsonElement r4 = (kotlinx.serialization.json.JsonElement) r4     // Catch: java.lang.Throwable -> L73
            if (r4 == 0) goto L89
            boolean r2 = r4 instanceof kotlinx.serialization.json.JsonNull     // Catch: java.lang.Throwable -> L73
            if (r2 != 0) goto L69
            goto L6a
        L69:
            r4 = r0
        L6a:
            if (r4 == 0) goto L89
            if (r1 == 0) goto L75
            java.lang.String r2 = r1.getType()     // Catch: java.lang.Throwable -> L73
            goto L76
        L73:
            r4 = move-exception
            goto L8f
        L75:
            r2 = r0
        L76:
            Nm.b r3 = Ry0.C0807b.a     // Catch: java.lang.Throwable -> L73
            kotlinx.serialization.KSerializer r2 = r3.a(r2)     // Catch: java.lang.Throwable -> L73
            Ry0.b r3 = Ry0.C0809d.d()     // Catch: java.lang.Throwable -> L73
            My0.c r2 = (My0.c) r2     // Catch: java.lang.Throwable -> L73
            java.lang.Object r4 = r3.d(r2, r4)     // Catch: java.lang.Throwable -> L73
            com.kakao.talk.bubble.alimtalk.model.AlimtalkContent r4 = (com.kakao.talk.bubble.alimtalk.model.AlimtalkContent) r4     // Catch: java.lang.Throwable -> L73
            goto L8a
        L89:
            r4 = r0
        L8a:
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L73
            goto L99
        L8f:
            kotlin.Result$Companion r2 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
        L99:
            boolean r2 = kotlin.Result.g(r4)
            if (r2 == 0) goto La0
            goto La1
        La0:
            r0 = r4
        La1:
            com.kakao.talk.bubble.alimtalk.model.AlimtalkContent r0 = (com.kakao.talk.bubble.alimtalk.model.AlimtalkContent) r0
            com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment r4 = new com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment
            r4.<init>(r5, r1, r0)
            return r4
        La9:
            kotlinx.serialization.SerializationException r4 = new kotlinx.serialization.SerializationException
            java.lang.String r5 = "JsonDecoder required."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Ry0.C0806a.deserialize(kotlinx.serialization.encoding.Decoder):com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, AlimtalkAttachment value) throws SerializationException {
        Intrinsics.j(encoder, "encoder");
        Intrinsics.j(value, "value");
        t tVar = encoder instanceof t ? (t) encoder : null;
        if (tVar == null) {
            throw new SerializationException("JsonEncoder required.");
        }
        D d = new D();
        String strA = value.getAckReceiveKey();
        if (strA != null) {
            d.b("ka", k.c(strA));
        }
        AlimtalkInfo alimtalkInfoC = value.getInfo();
        if (alimtalkInfoC != null) {
            d.b("P", C0809d.d().e(a.u(AlimtalkInfo.INSTANCE.serializer()), alimtalkInfoC));
        }
        AlimtalkContent alimtalkContentB = value.getContent();
        if (alimtalkContentB != null) {
            p pVarF = C0809d.d().a().f(Reflection.c(AlimtalkContent.class), alimtalkContentB);
            if (pVarF == null) {
                throw new SerializationException("Cannot find serializer for content type " + Reflection.c(alimtalkContentB.getClass()) + " during serialization. Is it registered in the module?");
            }
            d.b("C", C0809d.d().e(pVarF, alimtalkContentB));
        }
        tVar.p(d.a());
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }
}
