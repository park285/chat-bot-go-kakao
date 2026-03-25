package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Tm.b;
import com.kakao.talk.bubble.leverage.model.component.Extra;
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

/* JADX INFO: compiled from: Thumbnail.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b(\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002)LBW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB]\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010 J\u001a\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010*\u0012\u0004\b.\u0010/\u001a\u0004\b+\u0010 \"\u0004\b,\u0010-R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010*\u0012\u0004\b1\u0010/\u001a\u0004\b)\u0010 \"\u0004\b0\u0010-R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b8\u0010/\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u00109\u0012\u0004\b>\u0010/\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u00109\u0012\u0004\bA\u0010/\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010B\u0012\u0004\bG\u0010/\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010H\u0012\u0004\bK\u0010/\u001a\u0004\b2\u0010#\"\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "LTm/b;", "", "width", "height", "", "live", "playtime", "imageCrop", "Lcom/kakao/talk/bubble/leverage/model/component/Extra;", "extra", "", "thumbnailUrl", "<init>", "(IILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/kakao/talk/bubble/leverage/model/component/Extra;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/kakao/talk/bubble/leverage/model/component/Extra;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()Z", "g", "f", "b", "()I", "isValid", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "d", "setWidth", "(I)V", "getWidth$annotations", "()V", "setHeight", "getHeight$annotations", "c", "Ljava/lang/Boolean;", "getLive", "()Ljava/lang/Boolean;", "setLive", "(Ljava/lang/Boolean;)V", "getLive$annotations", "Ljava/lang/Integer;", "getPlaytime", "()Ljava/lang/Integer;", "setPlaytime", "(Ljava/lang/Integer;)V", "getPlaytime$annotations", "getImageCrop", "setImageCrop", "getImageCrop$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Extra;", "getExtra", "()Lcom/kakao/talk/bubble/leverage/model/component/Extra;", "setExtra", "(Lcom/kakao/talk/bubble/leverage/model/component/Extra;)V", "getExtra$annotations", "Ljava/lang/String;", "setThumbnailUrl", "(Ljava/lang/String;)V", "getThumbnailUrl$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Thumbnail implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Boolean live;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Integer playtime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer imageCrop;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public Extra extra;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String thumbnailUrl;

    /* JADX INFO: compiled from: Thumbnail.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Thumbnail> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Thumbnail.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/Thumbnail.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Thumbnail> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.Thumbnail", aVar, 7);
            j0.p("W", true);
            j0.p("H", true);
            j0.p("LI", true);
            j0.p("PT", true);
            j0.p("SC", true);
            j0.p("EX", true);
            j0.p("THU", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Thumbnail deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            String str;
            int i;
            int i2;
            Boolean bool;
            Integer num;
            Integer num2;
            Extra extra;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                int iE2 = cVarB.e(serialDescriptor, 1);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, (Object) null);
                X x = X.a;
                Integer num3 = (Integer) cVarB.y(serialDescriptor, 3, x, (Object) null);
                Integer num4 = (Integer) cVarB.y(serialDescriptor, 4, x, (Object) null);
                Extra extra2 = (Extra) cVarB.y(serialDescriptor, 5, Extra.a.a, (Object) null);
                str = (String) cVarB.y(serialDescriptor, 6, Y0.a, (Object) null);
                extra = extra2;
                num = num3;
                num2 = num4;
                bool = bool2;
                i = iE2;
                i2 = 127;
            } else {
                boolean z = true;
                iE = 0;
                int i3 = 0;
                Boolean bool3 = null;
                Integer num5 = null;
                Integer num6 = null;
                Extra extra3 = null;
                int iE3 = 0;
                String str2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            break;
                        case 0:
                            i3 |= 1;
                            iE = cVarB.e(serialDescriptor, 0);
                            continue;
                        case 1:
                            iE3 = cVarB.e(serialDescriptor, 1);
                            i3 |= 2;
                            continue;
                        case 2:
                            bool3 = (Boolean) cVarB.y(serialDescriptor, 2, i.a, bool3);
                            i3 |= 4;
                            break;
                        case 3:
                            num5 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num5);
                            i3 |= 8;
                            break;
                        case 4:
                            num6 = (Integer) cVarB.y(serialDescriptor, 4, X.a, num6);
                            i3 |= 16;
                            break;
                        case 5:
                            extra3 = (Extra) cVarB.y(serialDescriptor, 5, Extra.a.a, extra3);
                            i3 |= 32;
                            break;
                        case 6:
                            str2 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str2);
                            i3 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str2;
                i = iE3;
                i2 = i3;
                bool = bool3;
                num = num5;
                num2 = num6;
                extra = extra3;
            }
            int i4 = iE;
            cVarB.c(serialDescriptor);
            return new Thumbnail(i2, i4, i, bool, num, num2, extra, str, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Thumbnail value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Thumbnail.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = X.a;
            return new KSerializer[]{kSerializer, kSerializer, Ny0.a.u(i.a), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(Extra.a.a), Ny0.a.u(Y0.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public Thumbnail() {
        this(0, 0, (Boolean) null, (Integer) null, (Integer) null, (Extra) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void h(Thumbnail self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.width != 0) {
            output.l(serialDesc, 0, self.width);
        }
        if (output.o(serialDesc, 1) || self.height != 0) {
            output.l(serialDesc, 1, self.height);
        }
        if (output.o(serialDesc, 2) || self.live != null) {
            output.z(serialDesc, 2, i.a, self.live);
        }
        if (output.o(serialDesc, 3) || self.playtime != null) {
            output.z(serialDesc, 3, X.a, self.playtime);
        }
        if (output.o(serialDesc, 4) || self.imageCrop != null) {
            output.z(serialDesc, 4, X.a, self.imageCrop);
        }
        if (output.o(serialDesc, 5) || self.extra != null) {
            output.z(serialDesc, 5, Extra.a.a, self.extra);
        }
        if (!output.o(serialDesc, 6) && self.thumbnailUrl == null) {
            return;
        }
        output.z(serialDesc, 6, Y0.a, self.thumbnailUrl);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final int b() {
        Integer num = this.playtime;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public final boolean e() {
        Extra extra = this.extra;
        if (extra != null) {
            return extra.getIsKar();
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Thumbnail)) {
            return false;
        }
        Thumbnail thumbnail = (Thumbnail) other;
        return this.width == thumbnail.width && this.height == thumbnail.height && Intrinsics.e(this.live, thumbnail.live) && Intrinsics.e(this.playtime, thumbnail.playtime) && Intrinsics.e(this.imageCrop, thumbnail.imageCrop) && Intrinsics.e(this.extra, thumbnail.extra) && Intrinsics.e(this.thumbnailUrl, thumbnail.thumbnailUrl);
    }

    public final boolean f() {
        return Intrinsics.e(this.live, Boolean.TRUE);
    }

    public final boolean g() {
        Integer num = this.imageCrop;
        return num != null && num.intValue() == 1;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31;
        Boolean bool = this.live;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.playtime;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.imageCrop;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Extra extra = this.extra;
        int iHashCode5 = (iHashCode4 + (extra == null ? 0 : extra.hashCode())) * 31;
        String str = this.thumbnailUrl;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @Override // Tm.b
    public boolean isValid() {
        String str = this.thumbnailUrl;
        return !(str == null || StringsKt__StringsKt.z0(str));
    }

    public String toString() {
        return "Thumbnail(width=" + this.width + ", height=" + this.height + ", live=" + this.live + ", playtime=" + this.playtime + ", imageCrop=" + this.imageCrop + ", extra=" + this.extra + ", thumbnailUrl=" + this.thumbnailUrl + ")";
    }

    public /* synthetic */ Thumbnail(int i, int i2, int i3, Boolean bool, Integer num, Integer num2, Extra extra, String str, T0 t0) {
        if ((i & 1) == 0) {
            this.width = 0;
        } else {
            this.width = i2;
        }
        if ((i & 2) == 0) {
            this.height = 0;
        } else {
            this.height = i3;
        }
        if ((i & 4) == 0) {
            this.live = null;
        } else {
            this.live = bool;
        }
        if ((i & 8) == 0) {
            this.playtime = null;
        } else {
            this.playtime = num;
        }
        if ((i & 16) == 0) {
            this.imageCrop = null;
        } else {
            this.imageCrop = num2;
        }
        if ((i & 32) == 0) {
            this.extra = null;
        } else {
            this.extra = extra;
        }
        if ((i & 64) == 0) {
            this.thumbnailUrl = null;
        } else {
            this.thumbnailUrl = str;
        }
    }

    public Thumbnail(int i, int i2, Boolean bool, Integer num, Integer num2, Extra extra, String str) {
        this.width = i;
        this.height = i2;
        this.live = bool;
        this.playtime = num;
        this.imageCrop = num2;
        this.extra = extra;
        this.thumbnailUrl = str;
    }

    public /* synthetic */ Thumbnail(int i, int i2, Boolean bool, Integer num, Integer num2, Extra extra, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : bool, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? null : num2, (i3 & 32) != 0 ? null : extra, (i3 & 64) != 0 ? null : str);
    }
}
