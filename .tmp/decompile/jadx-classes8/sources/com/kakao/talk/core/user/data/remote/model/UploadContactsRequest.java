package com.kakao.talk.core.user.data.remote.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Qy0.i;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: UploadContactsRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0087\b\u0018\u0000 62\u00020\u0001:\u0002!6BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB_\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010'\u0012\u0004\b*\u0010&\u001a\u0004\b(\u0010)R(\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010'\u0012\u0004\b-\u0010&\u001a\u0004\b,\u0010)R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010'\u0012\u0004\b0\u0010&\u001a\u0004\b/\u0010)R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010&\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsType;", "type", "", "", "contacts", "names", "removedContacts", "", "addFriendsToLimit", "<init>", "(Lcom/kakao/talk/core/user/data/remote/model/UploadContactsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/core/user/data/remote/model/UploadContactsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsType;", "getType", "()Lcom/kakao/talk/core/user/data/remote/model/UploadContactsType;", "getType$annotations", "()V", "Ljava/util/List;", "getContacts", "()Ljava/util/List;", "getContacts$annotations", "c", "getNames", "getNames$annotations", "d", "getRemovedContacts", "getRemovedContacts$annotations", "e", "Ljava/lang/Boolean;", "getAddFriendsToLimit", "()Ljava/lang/Boolean;", "getAddFriendsToLimit$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UploadContactsRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    @JvmField
    public static final KSerializer<Object>[] g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final UploadContactsType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<String> contacts;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<String> names;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> removedContacts;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean addFriendsToLimit;

    /* JADX INFO: compiled from: UploadContactsRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UploadContactsRequest> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UploadContactsRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/user/data/remote/model/UploadContactsRequest.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<UploadContactsRequest> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.user.data.remote.model.UploadContactsRequest", aVar, 5);
            j0.p("type", false);
            j0.p("contacts", false);
            j0.p("names", false);
            j0.p("removedContacts", false);
            j0.p("addFriendsToLimit", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UploadContactsRequest deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            UploadContactsType uploadContactsType;
            List list;
            List list2;
            List list3;
            Boolean bool;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = UploadContactsRequest.g;
            int i2 = 0;
            UploadContactsType uploadContactsType2 = null;
            if (cVarB.i()) {
                UploadContactsType uploadContactsType3 = (UploadContactsType) cVarB.s(serialDescriptor, 0, cVarArr[0], (Object) null);
                List list4 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                List list5 = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], (Object) null);
                list3 = (List) cVarB.y(serialDescriptor, 3, cVarArr[3], (Object) null);
                uploadContactsType = uploadContactsType3;
                bool = (Boolean) cVarB.y(serialDescriptor, 4, i.a, (Object) null);
                i = 31;
                list2 = list5;
                list = list4;
            } else {
                int i3 = 1;
                int i4 = 0;
                List list6 = null;
                List list7 = null;
                List list8 = null;
                Boolean bool2 = null;
                while (i3 != 0) {
                    int iU = cVarB.u(serialDescriptor);
                    int i5 = i2;
                    if (iU == -1) {
                        i2 = i5;
                        i3 = i2;
                    } else if (iU != 0) {
                        if (iU == 1) {
                            list6 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list6);
                            i4 |= 2;
                        } else if (iU == 2) {
                            list7 = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], list7);
                            i4 |= 4;
                        } else if (iU == 3) {
                            list8 = (List) cVarB.y(serialDescriptor, 3, cVarArr[3], list8);
                            i4 |= 8;
                        } else {
                            if (iU != 4) {
                                throw new UnknownFieldException(iU);
                            }
                            bool2 = (Boolean) cVarB.y(serialDescriptor, 4, i.a, bool2);
                            i4 |= 16;
                        }
                        i2 = i5;
                    } else {
                        uploadContactsType2 = (UploadContactsType) cVarB.s(serialDescriptor, i5, cVarArr[i5], uploadContactsType2);
                        i4 |= 1;
                        i2 = i5;
                    }
                }
                i = i4;
                uploadContactsType = uploadContactsType2;
                list = list6;
                list2 = list7;
                list3 = list8;
                bool = bool2;
            }
            cVarB.c(serialDescriptor);
            return new UploadContactsRequest(i, uploadContactsType, list, list2, list3, bool, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, UploadContactsRequest value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            UploadContactsRequest.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = UploadContactsRequest.g;
            return new KSerializer[]{kSerializerArr[0], kSerializerArr[1], Ny0.a.u(kSerializerArr[2]), Ny0.a.u(kSerializerArr[3]), Ny0.a.u(i.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        KSerializer<UploadContactsType> kSerializerSerializer = UploadContactsType.INSTANCE.serializer();
        Y0 y0 = Y0.a;
        g = new KSerializer[]{kSerializerSerializer, new f<>(y0), new f<>(y0), new f<>(y0), null};
    }

    public /* synthetic */ UploadContactsRequest(int i, UploadContactsType uploadContactsType, List list, List list2, List list3, Boolean bool, T0 t0) {
        if (31 != (i & 31)) {
            E0.b(i, 31, a.a.getDescriptor());
        }
        this.type = uploadContactsType;
        this.contacts = list;
        this.names = list2;
        this.removedContacts = list3;
        this.addFriendsToLimit = bool;
    }

    @JvmStatic
    public static final /* synthetic */ void b(UploadContactsRequest self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = g;
        output.B(serialDesc, 0, pVarArr[0], self.type);
        output.B(serialDesc, 1, pVarArr[1], self.contacts);
        output.z(serialDesc, 2, pVarArr[2], self.names);
        output.z(serialDesc, 3, pVarArr[3], self.removedContacts);
        output.z(serialDesc, 4, i.a, self.addFriendsToLimit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadContactsRequest)) {
            return false;
        }
        UploadContactsRequest uploadContactsRequest = (UploadContactsRequest) other;
        return this.type == uploadContactsRequest.type && Intrinsics.e(this.contacts, uploadContactsRequest.contacts) && Intrinsics.e(this.names, uploadContactsRequest.names) && Intrinsics.e(this.removedContacts, uploadContactsRequest.removedContacts) && Intrinsics.e(this.addFriendsToLimit, uploadContactsRequest.addFriendsToLimit);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.contacts.hashCode()) * 31;
        List<String> list = this.names;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.removedContacts;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.addFriendsToLimit;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "UploadContactsRequest(type=" + this.type + ", contacts=" + this.contacts + ", names=" + this.names + ", removedContacts=" + this.removedContacts + ", addFriendsToLimit=" + this.addFriendsToLimit + ")";
    }

    public UploadContactsRequest(UploadContactsType uploadContactsType, List<String> list, List<String> list2, List<String> list3, Boolean bool) {
        Intrinsics.j(uploadContactsType, "type");
        Intrinsics.j(list, "contacts");
        this.type = uploadContactsType;
        this.contacts = list;
        this.names = list2;
        this.removedContacts = list3;
        this.addFriendsToLimit = bool;
    }
}
