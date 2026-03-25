package com.kakao.talk.chat.media;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i0;
import Ry0.b;
import android.net.Uri;
import android.text.TextUtils;
import com.kakao.talk.db.model.chatlog.m;
import com.kakao.talk.drawer.model.a;
import com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile;
import com.kakao.talk.secret.LocoCipherHelper;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: ChatMediaUri.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\"\b\u0007\u0018\u0000 02\u00020\u0001:\u00031\u001a\u0016Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b$\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b\u001e\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b&\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010)R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001d\u0010,R\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010!\u001a\u0004\b*\u0010#R\u0011\u0010/\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b-\u0010#¨\u00062"}, d2 = {"Lcom/kakao/talk/chat/media/ChatMediaUri;", "", "Landroid/net/Uri;", "uri", "", "chatId", "chatLogId", "", "mediaType", "", "thumbnail", "token", "mediaFileKey", "thumbnailFileKey", "Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "secretInfo", "", "createAt", "useDrawerKage", "useWarehouseKage", "<init>", "(Landroid/net/Uri;JJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;IZZ)V", "a", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "b", "J", "()J", "c", "d", "Ljava/lang/String;", "e", "Z", "f", "()Z", "h", "()Ljava/lang/String;", "g", "i", "Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "()Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "j", "I", "()I", "k", "l", "isImage", "m", "SecretInfo", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatMediaUri {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Uri uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String mediaType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean thumbnail;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String token;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String mediaFileKey;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String thumbnailFileKey;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SecretInfo secretInfo;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int createAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean useDrawerKage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean useWarehouseKage;

    /* JADX INFO: compiled from: ChatMediaUri.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\u0016!B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001eR \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u0012\u0004\b \u0010\u001b\u001a\u0004\b\u0016\u0010\u0019¨\u0006\""}, d2 = {"Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "", "", "secretKey", "", "messageId", "hash", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;JLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getSecretKey$annotations", "()V", "b", "J", "()J", "getMessageId$annotations", "getHash$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SecretInfo {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String secretKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long messageId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String hash;

        /* JADX INFO: compiled from: ChatMediaUri.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SecretInfo> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: ChatMediaUri.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chat/media/ChatMediaUri.SecretInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SecretInfo> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.chat.media.ChatMediaUri.SecretInfo", aVar, 3);
                j0.p("secret_key", false);
                j0.p("message_id", false);
                j0.p("hash", false);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SecretInfo deserialize(Decoder decoder) throws UnknownFieldException {
                String strH;
                String strH2;
                long j;
                int i;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    strH = cVarB.h(serialDescriptor, 0);
                    long jD = cVarB.d(serialDescriptor, 1);
                    strH2 = cVarB.h(serialDescriptor, 2);
                    j = jD;
                    i = 7;
                } else {
                    strH = null;
                    boolean z = true;
                    int i2 = 0;
                    long jD2 = 0;
                    String strH3 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            strH = cVarB.h(serialDescriptor, 0);
                            i2 |= 1;
                        } else if (iU == 1) {
                            jD2 = cVarB.d(serialDescriptor, 1);
                            i2 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            strH3 = cVarB.h(serialDescriptor, 2);
                            i2 |= 4;
                        }
                    }
                    strH2 = strH3;
                    j = jD2;
                    i = i2;
                }
                String str = strH;
                cVarB.c(serialDescriptor);
                return new SecretInfo(i, str, j, strH2, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SecretInfo value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SecretInfo.d(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{y0, i0.a, y0};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public /* synthetic */ SecretInfo(int i, String str, long j, String str2, T0 t0) {
            if (7 != (i & 7)) {
                E0.b(i, 7, a.a.getDescriptor());
            }
            this.secretKey = str;
            this.messageId = j;
            this.hash = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void d(SecretInfo self, d output, SerialDescriptor serialDesc) {
            output.n(serialDesc, 0, self.secretKey);
            output.s(serialDesc, 1, self.messageId);
            output.n(serialDesc, 2, self.hash);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getHash() {
            return this.hash;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSecretKey() {
            return this.secretKey;
        }

        public SecretInfo(String str, long j, String str2) {
            Intrinsics.j(str, "secretKey");
            Intrinsics.j(str2, "hash");
            this.secretKey = str;
            this.messageId = j;
            this.hash = str2;
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.chat.media.ChatMediaUri$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatMediaUri.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0014\u0010#\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010$\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0014\u0010%\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010&\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0014\u0010'\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010(\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u001fR\u0014\u0010)\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0014\u0010*\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0014\u0010+\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0014\u0010,\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u001f¨\u0006-"}, d2 = {"Lcom/kakao/talk/chat/media/ChatMediaUri$a;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "Lcom/kakao/talk/chat/media/ChatMediaUri;", "a", "(Landroid/net/Uri;)Lcom/kakao/talk/chat/media/ChatMediaUri;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "c", "(Lcom/kakao/talk/db/model/chatlog/c;)Landroid/net/Uri;", "Lcom/kakao/talk/db/model/chatlog/m;", "", "position", "d", "(Lcom/kakao/talk/db/model/chatlog/m;I)Landroid/net/Uri;", "Lcom/kakao/talk/drawer/model/a;", "attributes", "e", "(Lcom/kakao/talk/drawer/model/a;)Landroid/net/Uri;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "mediaFile", "f", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)Landroid/net/Uri;", "Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "b", "(Lcom/kakao/talk/db/model/chatlog/c;)Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "", "SCHEME", "Ljava/lang/String;", "HOST", "MEDIA_TYPE_IMAGE", "MEDIA_TYPE_VIDEO", "PATH_CHATS", "PATH_CHAT_LOGS", "PATH_THUMBNAIL", "PARAM_TOKEN", "PARAM_MEDIA_FILE_KEY", "PARAM_THUMBNAIL_FILE_KEY", "PARAM_SECRET_INFO", "PARAM_CREATE_AT", "PARAM_USE_DRAWERKAGE", "PARAM_USE_WAREHOUSEKAGE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChatMediaUri a(Uri uri) {
            SecretInfo secretInfo;
            Intrinsics.j(uri, "uri");
            List<String> pathSegments = uri.getPathSegments();
            if (Intrinsics.e(uri.getScheme(), "content") && Intrinsics.e(uri.getHost(), "com.kakao.talk") && pathSegments.size() >= 5) {
                int i = 0;
                if (TextUtils.equals(pathSegments.get(0), "chats") && TextUtils.equals(pathSegments.get(2), "chat_logs")) {
                    String str = pathSegments.get(1);
                    Intrinsics.i(str, "get(...)");
                    long j = Long.parseLong(str);
                    String str2 = pathSegments.get(3);
                    Intrinsics.i(str2, "get(...)");
                    long j2 = Long.parseLong(str2);
                    String str3 = pathSegments.get(4);
                    boolean z = pathSegments.size() > 5 && Intrinsics.e(pathSegments.get(5), "thumbnail");
                    String queryParameter = uri.getQueryParameter("token");
                    String queryParameter2 = uri.getQueryParameter("media_file_key");
                    String queryParameter3 = uri.getQueryParameter("thumbnail_file_key");
                    String queryParameter4 = uri.getQueryParameter("secret_info");
                    if (queryParameter4 != null) {
                        b.a aVar = Ry0.b.d;
                        aVar.a();
                        secretInfo = (SecretInfo) aVar.c(SecretInfo.INSTANCE.serializer(), queryParameter4);
                    } else {
                        secretInfo = null;
                    }
                    try {
                        String queryParameter5 = uri.getQueryParameter("create_at");
                        if (queryParameter5 != null) {
                            i = Integer.parseInt(queryParameter5);
                        }
                    } catch (NumberFormatException unused) {
                    }
                    int i2 = i;
                    boolean z2 = Boolean.parseBoolean(uri.getQueryParameter("use_drawerkage"));
                    boolean z3 = Boolean.parseBoolean(uri.getQueryParameter("use_warehousekage"));
                    Intrinsics.g(str3);
                    return new ChatMediaUri(uri, j, j2, str3, z, queryParameter, queryParameter2, queryParameter3, secretInfo, i2, z2, z3);
                }
            }
            throw new IllegalArgumentException(("Invalid uri - " + uri).toString());
        }

        public final b b(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            b bVar = new b();
            bVar.b(chatLog.getChatRoomId());
            bVar.c(chatLog.getId());
            if (Ao.d.g(chatLog.v())) {
                bVar.e();
            } else if (chatLog.v() == Op.c.Video) {
                bVar.m();
            }
            bVar.j(chatLog.j());
            bVar.f(chatLog.Q0());
            bVar.i(chatLog.u1());
            LocoCipherHelper.a aVarS0 = chatLog.S0();
            if (chatLog.S0() != null) {
                Intrinsics.g(aVarS0);
                bVar.g(aVarS0.a(), aVarS0.b(), aVarS0.getHash());
            }
            bVar.d(chatLog.getCreatedAt());
            return bVar;
        }

        public final Uri c(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            return b(chatLog).h().a();
        }

        public final Uri d(m chatLog, int position) {
            Intrinsics.j(chatLog, "chatLog");
            b bVar = new b();
            bVar.b(chatLog.getChatRoomId());
            bVar.c(chatLog.getId());
            bVar.e();
            bVar.j(chatLog.L2(position));
            bVar.f(chatLog.z2(position));
            bVar.i(chatLog.J2(position));
            bVar.d(chatLog.getCreatedAt());
            return bVar.h().a();
        }

        public final Uri e(a attributes) {
            Intrinsics.j(attributes, "attributes");
            b bVar = new b();
            bVar.b(attributes.getChatId());
            bVar.c(attributes.getContentLogId());
            if (attributes.getContentType() == Au.c.VIDEO) {
                bVar.m();
            } else {
                bVar.e();
            }
            bVar.j(attributes.getKageToken());
            bVar.f(attributes.K());
            bVar.i(attributes.G());
            return bVar.h().k().a();
        }

        public final Uri f(MediaFile mediaFile) {
            Intrinsics.j(mediaFile, "mediaFile");
            b bVar = new b();
            bVar.b(mediaFile.getChatId());
            bVar.c(mediaFile.getLogId());
            if (mediaFile.getContentType() == kw.b.VIDEO) {
                bVar.m();
            } else {
                bVar.e();
            }
            bVar.j(mediaFile.getKageToken());
            bVar.f(mediaFile.H());
            bVar.i(mediaFile.q0());
            return bVar.h().l().a();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ChatMediaUri.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\r\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0011J%\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\u0000¢\u0006\u0004\b \u0010\u000bJ\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010$R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0016\u0010&\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010%R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010%R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010+R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0016\u0010.\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0016\u0010/\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010(¨\u00060"}, d2 = {"Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "", "<init>", "()V", "", "chatId", "b", "(J)Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "chatLogId", "c", "e", "()Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "m", "h", "", "token", "j", "(Ljava/lang/String;)Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "mediaFileKey", "f", "thumbnailFileKey", "i", "secretKey", "messageId", "hash", "g", "(Ljava/lang/String;JLjava/lang/String;)Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "", "createAt", "d", "(I)Lcom/kakao/talk/chat/media/ChatMediaUri$b;", "k", "l", "Landroid/net/Uri;", "a", "()Landroid/net/Uri;", "J", "Ljava/lang/String;", "mediaType", "", "Z", "thumbnail", "Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "Lcom/kakao/talk/chat/media/ChatMediaUri$SecretInfo;", "secretInfo", "I", "useDrawerKage", "useWarehouseKage", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public long chatId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public long chatLogId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String mediaType = "image";

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public boolean thumbnail;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public String token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public String mediaFileKey;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public String thumbnailFileKey;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public SecretInfo secretInfo;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int createAt;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public boolean useDrawerKage;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public boolean useWarehouseKage;

        public final Uri a() {
            long j = this.chatId;
            if (j <= 0) {
                throw new IllegalArgumentException(("Invalid chatId - " + j).toString());
            }
            long j2 = this.chatLogId;
            if (j2 <= 0) {
                throw new IllegalArgumentException(("Invalid chatLogId - " + j2).toString());
            }
            Uri.Builder builderAppendPath = new Uri.Builder().scheme("content").authority("com.kakao.talk").appendPath("chats").appendPath(String.valueOf(this.chatId)).appendPath("chat_logs").appendPath(String.valueOf(this.chatLogId)).appendPath(this.mediaType);
            if (this.thumbnail) {
                builderAppendPath.appendPath("thumbnail");
            }
            String str = this.token;
            if (str != null) {
                builderAppendPath.appendQueryParameter("token", str);
            }
            String str2 = this.mediaFileKey;
            if (str2 != null) {
                builderAppendPath.appendQueryParameter("media_file_key", str2);
            }
            String str3 = this.thumbnailFileKey;
            if (str3 != null) {
                builderAppendPath.appendQueryParameter("thumbnail_file_key", str3);
            }
            SecretInfo secretInfo = this.secretInfo;
            if (secretInfo != null) {
                b.a aVar = Ry0.b.d;
                aVar.a();
                builderAppendPath.appendQueryParameter("secret_info", aVar.b(Ny0.a.u(SecretInfo.INSTANCE.serializer()), secretInfo));
            }
            int i = this.createAt;
            if (i > 0) {
                builderAppendPath.appendQueryParameter("create_at", String.valueOf(i));
            }
            if (this.useDrawerKage) {
                builderAppendPath.appendQueryParameter("use_drawerkage", "true");
            }
            if (this.useWarehouseKage) {
                builderAppendPath.appendQueryParameter("use_warehousekage", "true");
            }
            Uri uriBuild = builderAppendPath.build();
            Intrinsics.i(uriBuild, "build(...)");
            return uriBuild;
        }

        public final b b(long chatId) {
            this.chatId = chatId;
            return this;
        }

        public final b c(long chatLogId) {
            this.chatLogId = chatLogId;
            return this;
        }

        public final b d(int createAt) {
            this.createAt = createAt;
            return this;
        }

        public final b e() {
            this.mediaType = "image";
            return this;
        }

        public final b f(String mediaFileKey) {
            this.mediaFileKey = mediaFileKey;
            return this;
        }

        public final b g(String secretKey, long messageId, String hash) {
            Intrinsics.j(secretKey, "secretKey");
            Intrinsics.j(hash, "hash");
            this.secretInfo = new SecretInfo(secretKey, messageId, hash);
            return this;
        }

        public final b h() {
            this.thumbnail = true;
            return this;
        }

        public final b i(String thumbnailFileKey) {
            this.thumbnailFileKey = thumbnailFileKey;
            return this;
        }

        public final b j(String token) {
            this.token = token;
            return this;
        }

        public final b k() {
            this.useDrawerKage = true;
            return this;
        }

        public final b l() {
            this.useWarehouseKage = true;
            return this;
        }

        public final b m() {
            this.mediaType = "video";
            return this;
        }
    }

    public ChatMediaUri(Uri uri, long j, long j2, String str, boolean z, String str2, String str3, String str4, SecretInfo secretInfo, int i, boolean z2, boolean z3) {
        Intrinsics.j(uri, "uri");
        Intrinsics.j(str, "mediaType");
        this.uri = uri;
        this.chatId = j;
        this.chatLogId = j2;
        this.mediaType = str;
        this.thumbnail = z;
        this.token = str2;
        this.mediaFileKey = str3;
        this.thumbnailFileKey = str4;
        this.secretInfo = secretInfo;
        this.createAt = i;
        this.useDrawerKage = z2;
        this.useWarehouseKage = z3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCreateAt() {
        return this.createAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMediaFileKey() {
        return this.mediaFileKey;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SecretInfo getSecretInfo() {
        return this.secretInfo;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getThumbnailFileKey() {
        return this.thumbnailFileKey;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getUseDrawerKage() {
        return this.useDrawerKage;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getUseWarehouseKage() {
        return this.useWarehouseKage;
    }

    public final boolean k() {
        return Intrinsics.e(this.mediaType, "image");
    }
}
