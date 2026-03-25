package com.kakao.talk.commerce.api;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: AdItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u001f-BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010\u0018R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010 \u0012\u0004\b%\u0010\"\u001a\u0004\b$\u0010\u0018R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010 \u0012\u0004\b'\u0010\"\u001a\u0004\b#\u0010\u0018R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010 \u0012\u0004\b*\u0010\"\u001a\u0004\b)\u0010\u0018R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010 \u0012\u0004\b+\u0010\"\u001a\u0004\b(\u0010\u0018R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010 \u0012\u0004\b,\u0010\"\u001a\u0004\b&\u0010\u0018¨\u0006."}, d2 = {"Lcom/kakao/talk/commerce/api/AdItem;", "", "", "seen0", "", "adContentId", "imageAlt", "imageUrl", "text", "tag", "searchKeyword", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/commerce/api/AdItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAdContentId$annotations", "()V", "b", "getImageAlt", "getImageAlt$annotations", "c", "getImageUrl$annotations", "d", "e", "getText$annotations", "getTag$annotations", "getSearchKeyword$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String adContentId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String imageAlt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String imageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String text;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String tag;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String searchKeyword;

    /* JADX INFO: compiled from: AdItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/api/AdItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/api/AdItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<AdItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AdItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/commerce/api/AdItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/commerce/api/AdItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/commerce/api/AdItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/commerce/api/AdItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<AdItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.commerce.api.AdItem", aVar, 6);
            j0.p("adContentId", false);
            j0.p("imageAlt", false);
            j0.p("imageUrl", false);
            j0.p("text", false);
            j0.p("tag", false);
            j0.p("searchKeyword", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AdItem deserialize(Decoder decoder) throws UnknownFieldException {
            String strH;
            String strH2;
            String str;
            String str2;
            String str3;
            String str4;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                strH = cVarB.h(serialDescriptor, 0);
                String strH3 = cVarB.h(serialDescriptor, 1);
                String strH4 = cVarB.h(serialDescriptor, 2);
                String strH5 = cVarB.h(serialDescriptor, 3);
                String strH6 = cVarB.h(serialDescriptor, 4);
                strH2 = cVarB.h(serialDescriptor, 5);
                str = strH5;
                str2 = strH6;
                str3 = strH4;
                str4 = strH3;
                i = 63;
            } else {
                strH = null;
                String strH7 = null;
                String strH8 = null;
                String strH9 = null;
                String strH10 = null;
                String strH11 = null;
                boolean z = true;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            strH = cVarB.h(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            strH11 = cVarB.h(serialDescriptor, 1);
                            i2 |= 2;
                            break;
                        case 2:
                            strH10 = cVarB.h(serialDescriptor, 2);
                            i2 |= 4;
                            break;
                        case 3:
                            strH8 = cVarB.h(serialDescriptor, 3);
                            i2 |= 8;
                            break;
                        case 4:
                            strH9 = cVarB.h(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            strH7 = cVarB.h(serialDescriptor, 5);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                strH2 = strH7;
                str = strH8;
                str2 = strH9;
                str3 = strH10;
                str4 = strH11;
                i = i2;
            }
            String str5 = strH;
            cVarB.c(serialDescriptor);
            return new AdItem(i, str5, str4, str3, str, str2, strH2, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, AdItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            AdItem.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{y0, y0, y0, y0, y0, y0};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ AdItem(int i, String str, String str2, String str3, String str4, String str5, String str6, T0 t0) {
        if (63 != (i & 63)) {
            E0.b(i, 63, a.a.getDescriptor());
        }
        this.adContentId = str;
        this.imageAlt = str2;
        this.imageUrl = str3;
        this.text = str4;
        this.tag = str5;
        this.searchKeyword = str6;
    }

    @JvmStatic
    public static final /* synthetic */ void f(AdItem self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.adContentId);
        output.n(serialDesc, 1, self.imageAlt);
        output.n(serialDesc, 2, self.imageUrl);
        output.n(serialDesc, 3, self.text);
        output.n(serialDesc, 4, self.tag);
        output.n(serialDesc, 5, self.searchKeyword);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAdContentId() {
        return this.adContentId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdItem)) {
            return false;
        }
        AdItem adItem = (AdItem) other;
        return Intrinsics.e(this.adContentId, adItem.adContentId) && Intrinsics.e(this.imageAlt, adItem.imageAlt) && Intrinsics.e(this.imageUrl, adItem.imageUrl) && Intrinsics.e(this.text, adItem.text) && Intrinsics.e(this.tag, adItem.tag) && Intrinsics.e(this.searchKeyword, adItem.searchKeyword);
    }

    public int hashCode() {
        return (((((((((this.adContentId.hashCode() * 31) + this.imageAlt.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.text.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.searchKeyword.hashCode();
    }

    public String toString() {
        return "AdItem(adContentId=" + this.adContentId + ", imageAlt=" + this.imageAlt + ", imageUrl=" + this.imageUrl + ", text=" + this.text + ", tag=" + this.tag + ", searchKeyword=" + this.searchKeyword + ")";
    }
}
