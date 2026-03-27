package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTitleDesc;
import en.d;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusImageTitle.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002\u0019(B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010!\u0012\u0004\b$\u0010 \u001a\u0004\b\"\u0010#R*\u0010\n\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010!\u0012\u0004\b'\u0010 \u001a\u0004\b\u0019\u0010#\"\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;", "Len/d;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "titleDesc", "", "thumbnailParam", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Ljava/lang/String;)V", "", "seen0", "thu", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "a", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "b", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTitleDesc;)V", "getTitleDesc$annotations", "()V", "Ljava/lang/String;", "getThumbnailParam", "()Ljava/lang/String;", "getThumbnailParam$annotations", "setThu", "(Ljava/lang/String;)V", "getThu$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusImageTitle implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PlusTitleDesc titleDesc;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String thumbnailParam;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String thu;

    /* JADX INFO: compiled from: PlusImageTitle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusImageTitle> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusImageTitle.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusImageTitle> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusImageTitle", aVar, 2);
            j0.p("TD", true);
            j0.p("THU", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusImageTitle deserialize(Decoder decoder) throws UnknownFieldException {
            PlusTitleDesc plusTitleDesc;
            String str;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            T0 t0 = null;
            if (cVarB.i()) {
                plusTitleDesc = (PlusTitleDesc) cVarB.y(serialDescriptor, 0, PlusTitleDesc.a.a, (Object) null);
                str = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                plusTitleDesc = null;
                String str2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        plusTitleDesc = (PlusTitleDesc) cVarB.y(serialDescriptor, 0, PlusTitleDesc.a.a, plusTitleDesc);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        str2 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str2);
                        i2 |= 2;
                    }
                }
                str = str2;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new PlusImageTitle(i, plusTitleDesc, str, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusImageTitle value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusImageTitle.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(PlusTitleDesc.a.a), Ny0.a.u(Y0.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlusImageTitle() {
        this((PlusTitleDesc) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    @JvmStatic
    public static final /* synthetic */ void c(PlusImageTitle self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.titleDesc != null) {
            output.z(serialDesc, 0, PlusTitleDesc.a.a, self.titleDesc);
        }
        if (!output.o(serialDesc, 1) && Intrinsics.e(self.a(), self.thumbnailParam)) {
            return;
        }
        output.z(serialDesc, 1, Y0.a, self.a());
    }

    public final String a() {
        String str;
        String str2 = this.thu;
        if (str2 == null || StringsKt__StringsKt.z0(str2) || (str = this.thu) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str).toString();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PlusTitleDesc getTitleDesc() {
        return this.titleDesc;
    }

    @Override // en.d
    public boolean isValid() {
        String strB;
        PlusTitleDesc plusTitleDesc = this.titleDesc;
        return (plusTitleDesc == null || (strB = plusTitleDesc.b()) == null || !(StringsKt__StringsKt.z0(strB) ^ true)) ? false : true;
    }

    public /* synthetic */ PlusImageTitle(int i, PlusTitleDesc plusTitleDesc, String str, T0 t0) {
        if ((i & 1) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = plusTitleDesc;
        }
        this.thumbnailParam = null;
        if ((i & 2) == 0) {
            this.thu = null;
        } else {
            this.thu = str;
        }
    }

    public PlusImageTitle(PlusTitleDesc plusTitleDesc, String str) {
        this.titleDesc = plusTitleDesc;
        this.thumbnailParam = str;
        this.thu = str;
    }

    public /* synthetic */ PlusImageTitle(PlusTitleDesc plusTitleDesc, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusTitleDesc, (i & 2) != 0 ? null : str);
    }
}
