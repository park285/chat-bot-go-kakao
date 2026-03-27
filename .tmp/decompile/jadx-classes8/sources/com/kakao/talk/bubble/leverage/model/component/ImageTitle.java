package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Tm.b;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: ImageTitle.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002 ,B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0019R\u0013\u0010+\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b \u0010\u0019¨\u0006-"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;", "LTm/b;", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "titleDesc", "", "thumbnail", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/TitleDesc;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "b", "()Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;", "setTitleDesc", "(Lcom/kakao/talk/bubble/leverage/model/component/TitleDesc;)V", "getTitleDesc$annotations", "()V", "Ljava/lang/String;", "getThumbnail", "getThumbnail$annotations", "thu", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class ImageTitle implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public TitleDesc titleDesc;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String thumbnail;

    /* JADX INFO: compiled from: ImageTitle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ImageTitle> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ImageTitle.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/ImageTitle.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ImageTitle> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.ImageTitle", aVar, 2);
            j0.p("TD", true);
            j0.p("THU", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ImageTitle deserialize(Decoder decoder) throws UnknownFieldException {
            TitleDesc titleDesc;
            String str;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            T0 t0 = null;
            if (cVarB.i()) {
                titleDesc = (TitleDesc) cVarB.y(serialDescriptor, 0, TitleDesc.a.a, (Object) null);
                str = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                titleDesc = null;
                String str2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        titleDesc = (TitleDesc) cVarB.y(serialDescriptor, 0, TitleDesc.a.a, titleDesc);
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
            return new ImageTitle(i, titleDesc, str, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ImageTitle value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ImageTitle.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(TitleDesc.a.a), Ny0.a.u(Y0.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageTitle() {
        this((TitleDesc) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    @JvmStatic
    public static final /* synthetic */ void c(ImageTitle self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.titleDesc != null) {
            output.z(serialDesc, 0, TitleDesc.a.a, self.titleDesc);
        }
        if (!output.o(serialDesc, 1) && self.thumbnail == null) {
            return;
        }
        output.z(serialDesc, 1, Y0.a, self.thumbnail);
    }

    public final String a() {
        String str = this.thumbnail;
        if (str != null) {
            if (StringsKt__StringsKt.z0(str)) {
                str = null;
            }
            if (str != null) {
                return StringsKt__StringsKt.K1(str).toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TitleDesc getTitleDesc() {
        return this.titleDesc;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageTitle)) {
            return false;
        }
        ImageTitle imageTitle = (ImageTitle) other;
        return Intrinsics.e(this.titleDesc, imageTitle.titleDesc) && Intrinsics.e(this.thumbnail, imageTitle.thumbnail);
    }

    public int hashCode() {
        TitleDesc titleDesc = this.titleDesc;
        int iHashCode = (titleDesc == null ? 0 : titleDesc.hashCode()) * 31;
        String str = this.thumbnail;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // Tm.b
    public boolean isValid() {
        String strD;
        TitleDesc titleDesc = this.titleDesc;
        return (titleDesc == null || (strD = titleDesc.d()) == null || StringsKt__StringsKt.z0(strD)) ? false : true;
    }

    public String toString() {
        return "ImageTitle(titleDesc=" + this.titleDesc + ", thumbnail=" + this.thumbnail + ")";
    }

    public /* synthetic */ ImageTitle(int i, TitleDesc titleDesc, String str, T0 t0) {
        if ((i & 1) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = titleDesc;
        }
        if ((i & 2) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = str;
        }
    }

    public ImageTitle(TitleDesc titleDesc, String str) {
        this.titleDesc = titleDesc;
        this.thumbnail = str;
    }

    public /* synthetic */ ImageTitle(TitleDesc titleDesc, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : titleDesc, (i & 2) != 0 ? null : str);
    }
}
