package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.ChatRoomEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1630d extends AbstractC1628c {
    public final s5.s b;
    public final s5.j<ChatRoomEntity> c;
    public final s5.i<ChatRoomEntity> d;
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;

    /* JADX INFO: renamed from: as.d$a */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class a implements Callable<List<ChatRoomEntity>> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ChatRoomEntity> call() throws Exception {
            int i;
            int i2;
            Long lValueOf;
            int i3;
            int i4;
            Long l;
            int i5;
            int i6;
            Integer num;
            int i7;
            int i8;
            String str;
            int i9;
            int i10;
            Boolean boolValueOf;
            int i11;
            int i12;
            String str2;
            int i13;
            int i14;
            Integer num2;
            int i15;
            int i16;
            Long l2;
            int i17;
            int i18;
            Long l3;
            int i19;
            int i20;
            String str3;
            int i21;
            int i22;
            Long l4;
            int i23;
            int i24;
            String str4;
            int i25;
            int i26;
            String str5;
            int i27;
            int i28;
            String str6;
            int i29;
            int i30;
            Long l5;
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "members");
                int iD5 = w5.a.d(cursorC, "active_member_ids");
                int iD6 = w5.a.d(cursorC, "last_log_id");
                int iD7 = w5.a.d(cursorC, "last_message");
                int iD8 = w5.a.d(cursorC, "last_updated_at");
                int iD9 = w5.a.d(cursorC, "unread_count");
                int iD10 = w5.a.d(cursorC, "watermarks");
                int iD11 = w5.a.d(cursorC, "temporary_message");
                int iD12 = w5.a.d(cursorC, "v");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "last_read_log_id");
                int iD15 = w5.a.d(cursorC, "last_update_seen_id");
                int iD16 = w5.a.d(cursorC, "active_members_count");
                int iD17 = w5.a.d(cursorC, "meta");
                int iD18 = w5.a.d(cursorC, "is_hint");
                int iD19 = w5.a.d(cursorC, "private_meta");
                int iD20 = w5.a.d(cursorC, "last_chat_log_type");
                int iD21 = w5.a.d(cursorC, "schat_token");
                int iD22 = w5.a.d(cursorC, "last_skey_token");
                int iD23 = w5.a.d(cursorC, "last_pk_tokens");
                int iD24 = w5.a.d(cursorC, "link_id");
                int iD25 = w5.a.d(cursorC, "moim_meta");
                int iD26 = w5.a.d(cursorC, "invite_info");
                int iD27 = w5.a.d(cursorC, "blinded_member_ids");
                int iD28 = w5.a.d(cursorC, "mute_until_at");
                int iD29 = w5.a.d(cursorC, "last_joined_log_id");
                int i31 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf2 = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    Long lValueOf3 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    Long lValueOf4 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                    Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i32 = i31;
                    if (cursorC.isNull(i32)) {
                        int i33 = iD15;
                        i = iD;
                        i2 = i33;
                        lValueOf = null;
                    } else {
                        int i34 = iD15;
                        i = iD;
                        i2 = i34;
                        lValueOf = Long.valueOf(cursorC.getLong(i32));
                    }
                    if (cursorC.isNull(i2)) {
                        int i35 = iD16;
                        i3 = i2;
                        i4 = i35;
                        l = null;
                    } else {
                        Long lValueOf5 = Long.valueOf(cursorC.getLong(i2));
                        int i36 = iD16;
                        i3 = i2;
                        i4 = i36;
                        l = lValueOf5;
                    }
                    if (cursorC.isNull(i4)) {
                        int i37 = iD17;
                        i5 = i4;
                        i6 = i37;
                        num = null;
                    } else {
                        Integer numValueOf2 = Integer.valueOf(cursorC.getInt(i4));
                        int i38 = iD17;
                        i5 = i4;
                        i6 = i38;
                        num = numValueOf2;
                    }
                    if (cursorC.isNull(i6)) {
                        int i39 = iD18;
                        i7 = i6;
                        i8 = i39;
                        str = null;
                    } else {
                        String string9 = cursorC.getString(i6);
                        int i40 = iD18;
                        i7 = i6;
                        i8 = i40;
                        str = string9;
                    }
                    Integer numValueOf3 = cursorC.isNull(i8) ? null : Integer.valueOf(cursorC.getInt(i8));
                    if (numValueOf3 == null) {
                        int i41 = iD19;
                        i9 = i8;
                        i10 = i41;
                        boolValueOf = null;
                    } else {
                        int i42 = iD19;
                        i9 = i8;
                        i10 = i42;
                        boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    if (cursorC.isNull(i10)) {
                        int i43 = iD20;
                        i11 = i10;
                        i12 = i43;
                        str2 = null;
                    } else {
                        String string10 = cursorC.getString(i10);
                        int i44 = iD20;
                        i11 = i10;
                        i12 = i44;
                        str2 = string10;
                    }
                    if (cursorC.isNull(i12)) {
                        int i45 = iD21;
                        i13 = i12;
                        i14 = i45;
                        num2 = null;
                    } else {
                        Integer numValueOf4 = Integer.valueOf(cursorC.getInt(i12));
                        int i46 = iD21;
                        i13 = i12;
                        i14 = i46;
                        num2 = numValueOf4;
                    }
                    if (cursorC.isNull(i14)) {
                        int i47 = iD22;
                        i15 = i14;
                        i16 = i47;
                        l2 = null;
                    } else {
                        Long lValueOf6 = Long.valueOf(cursorC.getLong(i14));
                        int i48 = iD22;
                        i15 = i14;
                        i16 = i48;
                        l2 = lValueOf6;
                    }
                    if (cursorC.isNull(i16)) {
                        int i49 = iD23;
                        i17 = i16;
                        i18 = i49;
                        l3 = null;
                    } else {
                        Long lValueOf7 = Long.valueOf(cursorC.getLong(i16));
                        int i50 = iD23;
                        i17 = i16;
                        i18 = i50;
                        l3 = lValueOf7;
                    }
                    if (cursorC.isNull(i18)) {
                        int i51 = iD24;
                        i19 = i18;
                        i20 = i51;
                        str3 = null;
                    } else {
                        String string11 = cursorC.getString(i18);
                        int i52 = iD24;
                        i19 = i18;
                        i20 = i52;
                        str3 = string11;
                    }
                    if (cursorC.isNull(i20)) {
                        int i53 = iD25;
                        i21 = i20;
                        i22 = i53;
                        l4 = null;
                    } else {
                        Long lValueOf8 = Long.valueOf(cursorC.getLong(i20));
                        int i54 = iD25;
                        i21 = i20;
                        i22 = i54;
                        l4 = lValueOf8;
                    }
                    if (cursorC.isNull(i22)) {
                        int i55 = iD26;
                        i23 = i22;
                        i24 = i55;
                        str4 = null;
                    } else {
                        String string12 = cursorC.getString(i22);
                        int i56 = iD26;
                        i23 = i22;
                        i24 = i56;
                        str4 = string12;
                    }
                    if (cursorC.isNull(i24)) {
                        int i57 = iD27;
                        i25 = i24;
                        i26 = i57;
                        str5 = null;
                    } else {
                        String string13 = cursorC.getString(i24);
                        int i58 = iD27;
                        i25 = i24;
                        i26 = i58;
                        str5 = string13;
                    }
                    if (cursorC.isNull(i26)) {
                        int i59 = iD28;
                        i27 = i26;
                        i28 = i59;
                        str6 = null;
                    } else {
                        String string14 = cursorC.getString(i26);
                        int i60 = iD28;
                        i27 = i26;
                        i28 = i60;
                        str6 = string14;
                    }
                    if (cursorC.isNull(i28)) {
                        int i61 = iD29;
                        i29 = i28;
                        i30 = i61;
                        l5 = null;
                    } else {
                        Long lValueOf9 = Long.valueOf(cursorC.getLong(i28));
                        int i62 = iD29;
                        i29 = i28;
                        i30 = i62;
                        l5 = lValueOf9;
                    }
                    int i63 = i30;
                    arrayList.add(new ChatRoomEntity(lValueOf2, j, string, string2, string3, lValueOf3, string4, lValueOf4, numValueOf, string5, string6, string7, string8, lValueOf, l, num, str, boolValueOf, str2, num2, l2, l3, str3, l4, str4, str5, str6, l5, cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30))));
                    iD = i;
                    iD15 = i3;
                    iD16 = i5;
                    iD17 = i7;
                    iD18 = i9;
                    iD19 = i11;
                    iD20 = i13;
                    iD21 = i15;
                    iD22 = i17;
                    iD23 = i19;
                    iD24 = i21;
                    iD25 = i23;
                    iD26 = i25;
                    iD27 = i27;
                    iD28 = i29;
                    iD29 = i63;
                    i31 = i32;
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.d$b */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class b implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.d$c */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class c implements Callable<List<ChatRoomEntity>> {
        public final /* synthetic */ s5.v C;

        public c(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ChatRoomEntity> call() throws Exception {
            int i;
            int i2;
            Long lValueOf;
            int i3;
            int i4;
            Long l;
            int i5;
            int i6;
            Integer num;
            int i7;
            int i8;
            String str;
            int i9;
            int i10;
            Boolean boolValueOf;
            int i11;
            int i12;
            String str2;
            int i13;
            int i14;
            Integer num2;
            int i15;
            int i16;
            Long l2;
            int i17;
            int i18;
            Long l3;
            int i19;
            int i20;
            String str3;
            int i21;
            int i22;
            Long l4;
            int i23;
            int i24;
            String str4;
            int i25;
            int i26;
            String str5;
            int i27;
            int i28;
            String str6;
            int i29;
            int i30;
            Long l5;
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "members");
                int iD5 = w5.a.d(cursorC, "active_member_ids");
                int iD6 = w5.a.d(cursorC, "last_log_id");
                int iD7 = w5.a.d(cursorC, "last_message");
                int iD8 = w5.a.d(cursorC, "last_updated_at");
                int iD9 = w5.a.d(cursorC, "unread_count");
                int iD10 = w5.a.d(cursorC, "watermarks");
                int iD11 = w5.a.d(cursorC, "temporary_message");
                int iD12 = w5.a.d(cursorC, "v");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "last_read_log_id");
                int iD15 = w5.a.d(cursorC, "last_update_seen_id");
                int iD16 = w5.a.d(cursorC, "active_members_count");
                int iD17 = w5.a.d(cursorC, "meta");
                int iD18 = w5.a.d(cursorC, "is_hint");
                int iD19 = w5.a.d(cursorC, "private_meta");
                int iD20 = w5.a.d(cursorC, "last_chat_log_type");
                int iD21 = w5.a.d(cursorC, "schat_token");
                int iD22 = w5.a.d(cursorC, "last_skey_token");
                int iD23 = w5.a.d(cursorC, "last_pk_tokens");
                int iD24 = w5.a.d(cursorC, "link_id");
                int iD25 = w5.a.d(cursorC, "moim_meta");
                int iD26 = w5.a.d(cursorC, "invite_info");
                int iD27 = w5.a.d(cursorC, "blinded_member_ids");
                int iD28 = w5.a.d(cursorC, "mute_until_at");
                int iD29 = w5.a.d(cursorC, "last_joined_log_id");
                int i31 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf2 = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    Long lValueOf3 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    Long lValueOf4 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                    Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i32 = i31;
                    if (cursorC.isNull(i32)) {
                        int i33 = iD15;
                        i = iD;
                        i2 = i33;
                        lValueOf = null;
                    } else {
                        int i34 = iD15;
                        i = iD;
                        i2 = i34;
                        lValueOf = Long.valueOf(cursorC.getLong(i32));
                    }
                    if (cursorC.isNull(i2)) {
                        int i35 = iD16;
                        i3 = i2;
                        i4 = i35;
                        l = null;
                    } else {
                        Long lValueOf5 = Long.valueOf(cursorC.getLong(i2));
                        int i36 = iD16;
                        i3 = i2;
                        i4 = i36;
                        l = lValueOf5;
                    }
                    if (cursorC.isNull(i4)) {
                        int i37 = iD17;
                        i5 = i4;
                        i6 = i37;
                        num = null;
                    } else {
                        Integer numValueOf2 = Integer.valueOf(cursorC.getInt(i4));
                        int i38 = iD17;
                        i5 = i4;
                        i6 = i38;
                        num = numValueOf2;
                    }
                    if (cursorC.isNull(i6)) {
                        int i39 = iD18;
                        i7 = i6;
                        i8 = i39;
                        str = null;
                    } else {
                        String string9 = cursorC.getString(i6);
                        int i40 = iD18;
                        i7 = i6;
                        i8 = i40;
                        str = string9;
                    }
                    Integer numValueOf3 = cursorC.isNull(i8) ? null : Integer.valueOf(cursorC.getInt(i8));
                    if (numValueOf3 == null) {
                        int i41 = iD19;
                        i9 = i8;
                        i10 = i41;
                        boolValueOf = null;
                    } else {
                        int i42 = iD19;
                        i9 = i8;
                        i10 = i42;
                        boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    if (cursorC.isNull(i10)) {
                        int i43 = iD20;
                        i11 = i10;
                        i12 = i43;
                        str2 = null;
                    } else {
                        String string10 = cursorC.getString(i10);
                        int i44 = iD20;
                        i11 = i10;
                        i12 = i44;
                        str2 = string10;
                    }
                    if (cursorC.isNull(i12)) {
                        int i45 = iD21;
                        i13 = i12;
                        i14 = i45;
                        num2 = null;
                    } else {
                        Integer numValueOf4 = Integer.valueOf(cursorC.getInt(i12));
                        int i46 = iD21;
                        i13 = i12;
                        i14 = i46;
                        num2 = numValueOf4;
                    }
                    if (cursorC.isNull(i14)) {
                        int i47 = iD22;
                        i15 = i14;
                        i16 = i47;
                        l2 = null;
                    } else {
                        Long lValueOf6 = Long.valueOf(cursorC.getLong(i14));
                        int i48 = iD22;
                        i15 = i14;
                        i16 = i48;
                        l2 = lValueOf6;
                    }
                    if (cursorC.isNull(i16)) {
                        int i49 = iD23;
                        i17 = i16;
                        i18 = i49;
                        l3 = null;
                    } else {
                        Long lValueOf7 = Long.valueOf(cursorC.getLong(i16));
                        int i50 = iD23;
                        i17 = i16;
                        i18 = i50;
                        l3 = lValueOf7;
                    }
                    if (cursorC.isNull(i18)) {
                        int i51 = iD24;
                        i19 = i18;
                        i20 = i51;
                        str3 = null;
                    } else {
                        String string11 = cursorC.getString(i18);
                        int i52 = iD24;
                        i19 = i18;
                        i20 = i52;
                        str3 = string11;
                    }
                    if (cursorC.isNull(i20)) {
                        int i53 = iD25;
                        i21 = i20;
                        i22 = i53;
                        l4 = null;
                    } else {
                        Long lValueOf8 = Long.valueOf(cursorC.getLong(i20));
                        int i54 = iD25;
                        i21 = i20;
                        i22 = i54;
                        l4 = lValueOf8;
                    }
                    if (cursorC.isNull(i22)) {
                        int i55 = iD26;
                        i23 = i22;
                        i24 = i55;
                        str4 = null;
                    } else {
                        String string12 = cursorC.getString(i22);
                        int i56 = iD26;
                        i23 = i22;
                        i24 = i56;
                        str4 = string12;
                    }
                    if (cursorC.isNull(i24)) {
                        int i57 = iD27;
                        i25 = i24;
                        i26 = i57;
                        str5 = null;
                    } else {
                        String string13 = cursorC.getString(i24);
                        int i58 = iD27;
                        i25 = i24;
                        i26 = i58;
                        str5 = string13;
                    }
                    if (cursorC.isNull(i26)) {
                        int i59 = iD28;
                        i27 = i26;
                        i28 = i59;
                        str6 = null;
                    } else {
                        String string14 = cursorC.getString(i26);
                        int i60 = iD28;
                        i27 = i26;
                        i28 = i60;
                        str6 = string14;
                    }
                    if (cursorC.isNull(i28)) {
                        int i61 = iD29;
                        i29 = i28;
                        i30 = i61;
                        l5 = null;
                    } else {
                        Long lValueOf9 = Long.valueOf(cursorC.getLong(i28));
                        int i62 = iD29;
                        i29 = i28;
                        i30 = i62;
                        l5 = lValueOf9;
                    }
                    int i63 = i30;
                    arrayList.add(new ChatRoomEntity(lValueOf2, j, string, string2, string3, lValueOf3, string4, lValueOf4, numValueOf, string5, string6, string7, string8, lValueOf, l, num, str, boolValueOf, str2, num2, l2, l3, str3, l4, str4, str5, str6, l5, cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30))));
                    iD = i;
                    iD15 = i3;
                    iD16 = i5;
                    iD17 = i7;
                    iD18 = i9;
                    iD19 = i11;
                    iD20 = i13;
                    iD21 = i15;
                    iD22 = i17;
                    iD23 = i19;
                    iD24 = i21;
                    iD25 = i23;
                    iD26 = i25;
                    iD27 = i27;
                    iD28 = i29;
                    iD29 = i63;
                    i31 = i32;
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class CallableC0209d implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public CallableC0209d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.d$e */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class e implements Callable<ChatRoomEntity> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatRoomEntity call() throws Exception {
            ChatRoomEntity chatRoomEntity;
            Boolean boolValueOf;
            e eVar = this;
            Cursor cursorC = w5.b.c(C1630d.this.b, eVar.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "members");
                int iD5 = w5.a.d(cursorC, "active_member_ids");
                int iD6 = w5.a.d(cursorC, "last_log_id");
                int iD7 = w5.a.d(cursorC, "last_message");
                int iD8 = w5.a.d(cursorC, "last_updated_at");
                int iD9 = w5.a.d(cursorC, "unread_count");
                int iD10 = w5.a.d(cursorC, "watermarks");
                int iD11 = w5.a.d(cursorC, "temporary_message");
                int iD12 = w5.a.d(cursorC, "v");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "last_read_log_id");
                try {
                    int iD15 = w5.a.d(cursorC, "last_update_seen_id");
                    int iD16 = w5.a.d(cursorC, "active_members_count");
                    int iD17 = w5.a.d(cursorC, "meta");
                    int iD18 = w5.a.d(cursorC, "is_hint");
                    int iD19 = w5.a.d(cursorC, "private_meta");
                    int iD20 = w5.a.d(cursorC, "last_chat_log_type");
                    int iD21 = w5.a.d(cursorC, "schat_token");
                    int iD22 = w5.a.d(cursorC, "last_skey_token");
                    int iD23 = w5.a.d(cursorC, "last_pk_tokens");
                    int iD24 = w5.a.d(cursorC, "link_id");
                    int iD25 = w5.a.d(cursorC, "moim_meta");
                    int iD26 = w5.a.d(cursorC, "invite_info");
                    int iD27 = w5.a.d(cursorC, "blinded_member_ids");
                    int iD28 = w5.a.d(cursorC, "mute_until_at");
                    int iD29 = w5.a.d(cursorC, "last_joined_log_id");
                    if (cursorC.moveToFirst()) {
                        Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                        long j = cursorC.getLong(iD2);
                        String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                        String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                        String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                        Long lValueOf2 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                        String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                        Long lValueOf3 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                        Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                        String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                        String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                        String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                        String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                        Long lValueOf4 = cursorC.isNull(iD14) ? null : Long.valueOf(cursorC.getLong(iD14));
                        Long lValueOf5 = cursorC.isNull(iD15) ? null : Long.valueOf(cursorC.getLong(iD15));
                        Integer numValueOf2 = cursorC.isNull(iD16) ? null : Integer.valueOf(cursorC.getInt(iD16));
                        String string9 = cursorC.isNull(iD17) ? null : cursorC.getString(iD17);
                        Integer numValueOf3 = cursorC.isNull(iD18) ? null : Integer.valueOf(cursorC.getInt(iD18));
                        if (numValueOf3 == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                        }
                        chatRoomEntity = new ChatRoomEntity(lValueOf, j, string, string2, string3, lValueOf2, string4, lValueOf3, numValueOf, string5, string6, string7, string8, lValueOf4, lValueOf5, numValueOf2, string9, boolValueOf, cursorC.isNull(iD19) ? null : cursorC.getString(iD19), cursorC.isNull(iD20) ? null : Integer.valueOf(cursorC.getInt(iD20)), cursorC.isNull(iD21) ? null : Long.valueOf(cursorC.getLong(iD21)), cursorC.isNull(iD22) ? null : Long.valueOf(cursorC.getLong(iD22)), cursorC.isNull(iD23) ? null : cursorC.getString(iD23), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : cursorC.getString(iD25), cursorC.isNull(iD26) ? null : cursorC.getString(iD26), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.isNull(iD28) ? null : Long.valueOf(cursorC.getLong(iD28)), cursorC.isNull(iD29) ? null : Long.valueOf(cursorC.getLong(iD29)));
                    } else {
                        chatRoomEntity = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return chatRoomEntity;
                } catch (Throwable th) {
                    th = th;
                    eVar = this;
                    cursorC.close();
                    eVar.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.d$f */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class f implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public f(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorC.getLong(0)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.d$g */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class g extends s5.j<ChatRoomEntity> {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR IGNORE INTO `chat_rooms` (`_id`,`id`,`type`,`members`,`active_member_ids`,`last_log_id`,`last_message`,`last_updated_at`,`unread_count`,`watermarks`,`temporary_message`,`v`,`ext`,`last_read_log_id`,`last_update_seen_id`,`active_members_count`,`meta`,`is_hint`,`private_meta`,`last_chat_log_type`,`schat_token`,`last_skey_token`,`last_pk_tokens`,`link_id`,`moim_meta`,`invite_info`,`blinded_member_ids`,`mute_until_at`,`last_joined_log_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, ChatRoomEntity chatRoomEntity) {
            if (chatRoomEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, chatRoomEntity.getId().longValue());
            }
            lVar.i1(2, chatRoomEntity.getChatId());
            if (chatRoomEntity.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, chatRoomEntity.getType());
            }
            if (chatRoomEntity.getMembers() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, chatRoomEntity.getMembers());
            }
            if (chatRoomEntity.getActiveMemberIds() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, chatRoomEntity.getActiveMemberIds());
            }
            if (chatRoomEntity.getLastLogId() == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, chatRoomEntity.getLastLogId().longValue());
            }
            if (chatRoomEntity.getLastMessage() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, chatRoomEntity.getLastMessage());
            }
            if (chatRoomEntity.getLastUpdatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, chatRoomEntity.getLastUpdatedAt().longValue());
            }
            if (chatRoomEntity.getUnreadCount() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, chatRoomEntity.getUnreadCount().intValue());
            }
            if (chatRoomEntity.getWatermarks() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, chatRoomEntity.getWatermarks());
            }
            if (chatRoomEntity.getTemporaryMessage() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, chatRoomEntity.getTemporaryMessage());
            }
            if (chatRoomEntity.getV() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, chatRoomEntity.getV());
            }
            if (chatRoomEntity.getExt() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, chatRoomEntity.getExt());
            }
            if (chatRoomEntity.getLastReadLogId() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, chatRoomEntity.getLastReadLogId().longValue());
            }
            if (chatRoomEntity.getLastUpdateSeenId() == null) {
                lVar.N1(15);
            } else {
                lVar.i1(15, chatRoomEntity.getLastUpdateSeenId().longValue());
            }
            if (chatRoomEntity.getActiveMemberCount() == null) {
                lVar.N1(16);
            } else {
                lVar.i1(16, chatRoomEntity.getActiveMemberCount().intValue());
            }
            if (chatRoomEntity.getMeta() == null) {
                lVar.N1(17);
            } else {
                lVar.S0(17, chatRoomEntity.getMeta());
            }
            if ((chatRoomEntity.getIsHint() == null ? null : Integer.valueOf(chatRoomEntity.getIsHint().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(18);
            } else {
                lVar.i1(18, r3.intValue());
            }
            if (chatRoomEntity.getPrivateMeta() == null) {
                lVar.N1(19);
            } else {
                lVar.S0(19, chatRoomEntity.getPrivateMeta());
            }
            if (chatRoomEntity.getLastChatLogType() == null) {
                lVar.N1(20);
            } else {
                lVar.i1(20, chatRoomEntity.getLastChatLogType().intValue());
            }
            if (chatRoomEntity.getSchatToken() == null) {
                lVar.N1(21);
            } else {
                lVar.i1(21, chatRoomEntity.getSchatToken().longValue());
            }
            if (chatRoomEntity.getLastSkeyToken() == null) {
                lVar.N1(22);
            } else {
                lVar.i1(22, chatRoomEntity.getLastSkeyToken().longValue());
            }
            if (chatRoomEntity.getLastPkTokens() == null) {
                lVar.N1(23);
            } else {
                lVar.S0(23, chatRoomEntity.getLastPkTokens());
            }
            if (chatRoomEntity.getLinkId() == null) {
                lVar.N1(24);
            } else {
                lVar.i1(24, chatRoomEntity.getLinkId().longValue());
            }
            if (chatRoomEntity.getMoimMeta() == null) {
                lVar.N1(25);
            } else {
                lVar.S0(25, chatRoomEntity.getMoimMeta());
            }
            if (chatRoomEntity.getInviteInfo() == null) {
                lVar.N1(26);
            } else {
                lVar.S0(26, chatRoomEntity.getInviteInfo());
            }
            if (chatRoomEntity.getBlindedMemberIds() == null) {
                lVar.N1(27);
            } else {
                lVar.S0(27, chatRoomEntity.getBlindedMemberIds());
            }
            if (chatRoomEntity.getMuteUntilAt() == null) {
                lVar.N1(28);
            } else {
                lVar.i1(28, chatRoomEntity.getMuteUntilAt().longValue());
            }
            if (chatRoomEntity.getLastJoinedLogId() == null) {
                lVar.N1(29);
            } else {
                lVar.i1(29, chatRoomEntity.getLastJoinedLogId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.d$h */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class h extends s5.i<ChatRoomEntity> {
        public h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `chat_rooms` SET `_id` = ?,`id` = ?,`type` = ?,`members` = ?,`active_member_ids` = ?,`last_log_id` = ?,`last_message` = ?,`last_updated_at` = ?,`unread_count` = ?,`watermarks` = ?,`temporary_message` = ?,`v` = ?,`ext` = ?,`last_read_log_id` = ?,`last_update_seen_id` = ?,`active_members_count` = ?,`meta` = ?,`is_hint` = ?,`private_meta` = ?,`last_chat_log_type` = ?,`schat_token` = ?,`last_skey_token` = ?,`last_pk_tokens` = ?,`link_id` = ?,`moim_meta` = ?,`invite_info` = ?,`blinded_member_ids` = ?,`mute_until_at` = ?,`last_joined_log_id` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, ChatRoomEntity chatRoomEntity) {
            if (chatRoomEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, chatRoomEntity.getId().longValue());
            }
            lVar.i1(2, chatRoomEntity.getChatId());
            if (chatRoomEntity.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, chatRoomEntity.getType());
            }
            if (chatRoomEntity.getMembers() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, chatRoomEntity.getMembers());
            }
            if (chatRoomEntity.getActiveMemberIds() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, chatRoomEntity.getActiveMemberIds());
            }
            if (chatRoomEntity.getLastLogId() == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, chatRoomEntity.getLastLogId().longValue());
            }
            if (chatRoomEntity.getLastMessage() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, chatRoomEntity.getLastMessage());
            }
            if (chatRoomEntity.getLastUpdatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, chatRoomEntity.getLastUpdatedAt().longValue());
            }
            if (chatRoomEntity.getUnreadCount() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, chatRoomEntity.getUnreadCount().intValue());
            }
            if (chatRoomEntity.getWatermarks() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, chatRoomEntity.getWatermarks());
            }
            if (chatRoomEntity.getTemporaryMessage() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, chatRoomEntity.getTemporaryMessage());
            }
            if (chatRoomEntity.getV() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, chatRoomEntity.getV());
            }
            if (chatRoomEntity.getExt() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, chatRoomEntity.getExt());
            }
            if (chatRoomEntity.getLastReadLogId() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, chatRoomEntity.getLastReadLogId().longValue());
            }
            if (chatRoomEntity.getLastUpdateSeenId() == null) {
                lVar.N1(15);
            } else {
                lVar.i1(15, chatRoomEntity.getLastUpdateSeenId().longValue());
            }
            if (chatRoomEntity.getActiveMemberCount() == null) {
                lVar.N1(16);
            } else {
                lVar.i1(16, chatRoomEntity.getActiveMemberCount().intValue());
            }
            if (chatRoomEntity.getMeta() == null) {
                lVar.N1(17);
            } else {
                lVar.S0(17, chatRoomEntity.getMeta());
            }
            if ((chatRoomEntity.getIsHint() == null ? null : Integer.valueOf(chatRoomEntity.getIsHint().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(18);
            } else {
                lVar.i1(18, r3.intValue());
            }
            if (chatRoomEntity.getPrivateMeta() == null) {
                lVar.N1(19);
            } else {
                lVar.S0(19, chatRoomEntity.getPrivateMeta());
            }
            if (chatRoomEntity.getLastChatLogType() == null) {
                lVar.N1(20);
            } else {
                lVar.i1(20, chatRoomEntity.getLastChatLogType().intValue());
            }
            if (chatRoomEntity.getSchatToken() == null) {
                lVar.N1(21);
            } else {
                lVar.i1(21, chatRoomEntity.getSchatToken().longValue());
            }
            if (chatRoomEntity.getLastSkeyToken() == null) {
                lVar.N1(22);
            } else {
                lVar.i1(22, chatRoomEntity.getLastSkeyToken().longValue());
            }
            if (chatRoomEntity.getLastPkTokens() == null) {
                lVar.N1(23);
            } else {
                lVar.S0(23, chatRoomEntity.getLastPkTokens());
            }
            if (chatRoomEntity.getLinkId() == null) {
                lVar.N1(24);
            } else {
                lVar.i1(24, chatRoomEntity.getLinkId().longValue());
            }
            if (chatRoomEntity.getMoimMeta() == null) {
                lVar.N1(25);
            } else {
                lVar.S0(25, chatRoomEntity.getMoimMeta());
            }
            if (chatRoomEntity.getInviteInfo() == null) {
                lVar.N1(26);
            } else {
                lVar.S0(26, chatRoomEntity.getInviteInfo());
            }
            if (chatRoomEntity.getBlindedMemberIds() == null) {
                lVar.N1(27);
            } else {
                lVar.S0(27, chatRoomEntity.getBlindedMemberIds());
            }
            if (chatRoomEntity.getMuteUntilAt() == null) {
                lVar.N1(28);
            } else {
                lVar.i1(28, chatRoomEntity.getMuteUntilAt().longValue());
            }
            if (chatRoomEntity.getLastJoinedLogId() == null) {
                lVar.N1(29);
            } else {
                lVar.i1(29, chatRoomEntity.getLastJoinedLogId().longValue());
            }
            if (chatRoomEntity.getId() == null) {
                lVar.N1(30);
            } else {
                lVar.i1(30, chatRoomEntity.getId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.d$i */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class i extends s5.B {
        public i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_rooms";
        }
    }

    /* JADX INFO: renamed from: as.d$j */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class j extends s5.B {
        public j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_rooms WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.d$k */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class k extends s5.B {
        public k(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE chat_rooms SET meta = ? WHERE _id = ?";
        }
    }

    /* JADX INFO: renamed from: as.d$l */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class l implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public l(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorC.getLong(0)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.d$m */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class m implements Callable<List<ChatRoomEntity>> {
        public final /* synthetic */ s5.v C;

        public m(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ChatRoomEntity> call() throws Exception {
            int i;
            int i2;
            Long lValueOf;
            int i3;
            int i4;
            Long l;
            int i5;
            int i6;
            Integer num;
            int i7;
            int i8;
            String str;
            int i9;
            int i10;
            Boolean boolValueOf;
            int i11;
            int i12;
            String str2;
            int i13;
            int i14;
            Integer num2;
            int i15;
            int i16;
            Long l2;
            int i17;
            int i18;
            Long l3;
            int i19;
            int i20;
            String str3;
            int i21;
            int i22;
            Long l4;
            int i23;
            int i24;
            String str4;
            int i25;
            int i26;
            String str5;
            int i27;
            int i28;
            String str6;
            int i29;
            int i30;
            Long l5;
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "members");
                int iD5 = w5.a.d(cursorC, "active_member_ids");
                int iD6 = w5.a.d(cursorC, "last_log_id");
                int iD7 = w5.a.d(cursorC, "last_message");
                int iD8 = w5.a.d(cursorC, "last_updated_at");
                int iD9 = w5.a.d(cursorC, "unread_count");
                int iD10 = w5.a.d(cursorC, "watermarks");
                int iD11 = w5.a.d(cursorC, "temporary_message");
                int iD12 = w5.a.d(cursorC, "v");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "last_read_log_id");
                int iD15 = w5.a.d(cursorC, "last_update_seen_id");
                int iD16 = w5.a.d(cursorC, "active_members_count");
                int iD17 = w5.a.d(cursorC, "meta");
                int iD18 = w5.a.d(cursorC, "is_hint");
                int iD19 = w5.a.d(cursorC, "private_meta");
                int iD20 = w5.a.d(cursorC, "last_chat_log_type");
                int iD21 = w5.a.d(cursorC, "schat_token");
                int iD22 = w5.a.d(cursorC, "last_skey_token");
                int iD23 = w5.a.d(cursorC, "last_pk_tokens");
                int iD24 = w5.a.d(cursorC, "link_id");
                int iD25 = w5.a.d(cursorC, "moim_meta");
                int iD26 = w5.a.d(cursorC, "invite_info");
                int iD27 = w5.a.d(cursorC, "blinded_member_ids");
                int iD28 = w5.a.d(cursorC, "mute_until_at");
                int iD29 = w5.a.d(cursorC, "last_joined_log_id");
                int i31 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf2 = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    Long lValueOf3 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    Long lValueOf4 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                    Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i32 = i31;
                    if (cursorC.isNull(i32)) {
                        int i33 = iD15;
                        i = iD;
                        i2 = i33;
                        lValueOf = null;
                    } else {
                        int i34 = iD15;
                        i = iD;
                        i2 = i34;
                        lValueOf = Long.valueOf(cursorC.getLong(i32));
                    }
                    if (cursorC.isNull(i2)) {
                        int i35 = iD16;
                        i3 = i2;
                        i4 = i35;
                        l = null;
                    } else {
                        Long lValueOf5 = Long.valueOf(cursorC.getLong(i2));
                        int i36 = iD16;
                        i3 = i2;
                        i4 = i36;
                        l = lValueOf5;
                    }
                    if (cursorC.isNull(i4)) {
                        int i37 = iD17;
                        i5 = i4;
                        i6 = i37;
                        num = null;
                    } else {
                        Integer numValueOf2 = Integer.valueOf(cursorC.getInt(i4));
                        int i38 = iD17;
                        i5 = i4;
                        i6 = i38;
                        num = numValueOf2;
                    }
                    if (cursorC.isNull(i6)) {
                        int i39 = iD18;
                        i7 = i6;
                        i8 = i39;
                        str = null;
                    } else {
                        String string9 = cursorC.getString(i6);
                        int i40 = iD18;
                        i7 = i6;
                        i8 = i40;
                        str = string9;
                    }
                    Integer numValueOf3 = cursorC.isNull(i8) ? null : Integer.valueOf(cursorC.getInt(i8));
                    if (numValueOf3 == null) {
                        int i41 = iD19;
                        i9 = i8;
                        i10 = i41;
                        boolValueOf = null;
                    } else {
                        int i42 = iD19;
                        i9 = i8;
                        i10 = i42;
                        boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    if (cursorC.isNull(i10)) {
                        int i43 = iD20;
                        i11 = i10;
                        i12 = i43;
                        str2 = null;
                    } else {
                        String string10 = cursorC.getString(i10);
                        int i44 = iD20;
                        i11 = i10;
                        i12 = i44;
                        str2 = string10;
                    }
                    if (cursorC.isNull(i12)) {
                        int i45 = iD21;
                        i13 = i12;
                        i14 = i45;
                        num2 = null;
                    } else {
                        Integer numValueOf4 = Integer.valueOf(cursorC.getInt(i12));
                        int i46 = iD21;
                        i13 = i12;
                        i14 = i46;
                        num2 = numValueOf4;
                    }
                    if (cursorC.isNull(i14)) {
                        int i47 = iD22;
                        i15 = i14;
                        i16 = i47;
                        l2 = null;
                    } else {
                        Long lValueOf6 = Long.valueOf(cursorC.getLong(i14));
                        int i48 = iD22;
                        i15 = i14;
                        i16 = i48;
                        l2 = lValueOf6;
                    }
                    if (cursorC.isNull(i16)) {
                        int i49 = iD23;
                        i17 = i16;
                        i18 = i49;
                        l3 = null;
                    } else {
                        Long lValueOf7 = Long.valueOf(cursorC.getLong(i16));
                        int i50 = iD23;
                        i17 = i16;
                        i18 = i50;
                        l3 = lValueOf7;
                    }
                    if (cursorC.isNull(i18)) {
                        int i51 = iD24;
                        i19 = i18;
                        i20 = i51;
                        str3 = null;
                    } else {
                        String string11 = cursorC.getString(i18);
                        int i52 = iD24;
                        i19 = i18;
                        i20 = i52;
                        str3 = string11;
                    }
                    if (cursorC.isNull(i20)) {
                        int i53 = iD25;
                        i21 = i20;
                        i22 = i53;
                        l4 = null;
                    } else {
                        Long lValueOf8 = Long.valueOf(cursorC.getLong(i20));
                        int i54 = iD25;
                        i21 = i20;
                        i22 = i54;
                        l4 = lValueOf8;
                    }
                    if (cursorC.isNull(i22)) {
                        int i55 = iD26;
                        i23 = i22;
                        i24 = i55;
                        str4 = null;
                    } else {
                        String string12 = cursorC.getString(i22);
                        int i56 = iD26;
                        i23 = i22;
                        i24 = i56;
                        str4 = string12;
                    }
                    if (cursorC.isNull(i24)) {
                        int i57 = iD27;
                        i25 = i24;
                        i26 = i57;
                        str5 = null;
                    } else {
                        String string13 = cursorC.getString(i24);
                        int i58 = iD27;
                        i25 = i24;
                        i26 = i58;
                        str5 = string13;
                    }
                    if (cursorC.isNull(i26)) {
                        int i59 = iD28;
                        i27 = i26;
                        i28 = i59;
                        str6 = null;
                    } else {
                        String string14 = cursorC.getString(i26);
                        int i60 = iD28;
                        i27 = i26;
                        i28 = i60;
                        str6 = string14;
                    }
                    if (cursorC.isNull(i28)) {
                        int i61 = iD29;
                        i29 = i28;
                        i30 = i61;
                        l5 = null;
                    } else {
                        Long lValueOf9 = Long.valueOf(cursorC.getLong(i28));
                        int i62 = iD29;
                        i29 = i28;
                        i30 = i62;
                        l5 = lValueOf9;
                    }
                    int i63 = i30;
                    arrayList.add(new ChatRoomEntity(lValueOf2, j, string, string2, string3, lValueOf3, string4, lValueOf4, numValueOf, string5, string6, string7, string8, lValueOf, l, num, str, boolValueOf, str2, num2, l2, l3, str3, l4, str4, str5, str6, l5, cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30))));
                    iD = i;
                    iD15 = i3;
                    iD16 = i5;
                    iD17 = i7;
                    iD18 = i9;
                    iD19 = i11;
                    iD20 = i13;
                    iD21 = i15;
                    iD22 = i17;
                    iD23 = i19;
                    iD24 = i21;
                    iD25 = i23;
                    iD26 = i25;
                    iD27 = i27;
                    iD28 = i29;
                    iD29 = i63;
                    i31 = i32;
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.d$n */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class n implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public n(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.d$o */
    /* JADX INFO: compiled from: ChatDao_Impl.java */
    public class o implements Callable<List<ChatRoomEntity>> {
        public final /* synthetic */ s5.v C;

        public o(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ChatRoomEntity> call() throws Exception {
            int i;
            int i2;
            Long lValueOf;
            int i3;
            int i4;
            Long l;
            int i5;
            int i6;
            Integer num;
            int i7;
            int i8;
            String str;
            int i9;
            int i10;
            Boolean boolValueOf;
            int i11;
            int i12;
            String str2;
            int i13;
            int i14;
            Integer num2;
            int i15;
            int i16;
            Long l2;
            int i17;
            int i18;
            Long l3;
            int i19;
            int i20;
            String str3;
            int i21;
            int i22;
            Long l4;
            int i23;
            int i24;
            String str4;
            int i25;
            int i26;
            String str5;
            int i27;
            int i28;
            String str6;
            int i29;
            int i30;
            Long l5;
            Cursor cursorC = w5.b.c(C1630d.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "members");
                int iD5 = w5.a.d(cursorC, "active_member_ids");
                int iD6 = w5.a.d(cursorC, "last_log_id");
                int iD7 = w5.a.d(cursorC, "last_message");
                int iD8 = w5.a.d(cursorC, "last_updated_at");
                int iD9 = w5.a.d(cursorC, "unread_count");
                int iD10 = w5.a.d(cursorC, "watermarks");
                int iD11 = w5.a.d(cursorC, "temporary_message");
                int iD12 = w5.a.d(cursorC, "v");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "last_read_log_id");
                int iD15 = w5.a.d(cursorC, "last_update_seen_id");
                int iD16 = w5.a.d(cursorC, "active_members_count");
                int iD17 = w5.a.d(cursorC, "meta");
                int iD18 = w5.a.d(cursorC, "is_hint");
                int iD19 = w5.a.d(cursorC, "private_meta");
                int iD20 = w5.a.d(cursorC, "last_chat_log_type");
                int iD21 = w5.a.d(cursorC, "schat_token");
                int iD22 = w5.a.d(cursorC, "last_skey_token");
                int iD23 = w5.a.d(cursorC, "last_pk_tokens");
                int iD24 = w5.a.d(cursorC, "link_id");
                int iD25 = w5.a.d(cursorC, "moim_meta");
                int iD26 = w5.a.d(cursorC, "invite_info");
                int iD27 = w5.a.d(cursorC, "blinded_member_ids");
                int iD28 = w5.a.d(cursorC, "mute_until_at");
                int iD29 = w5.a.d(cursorC, "last_joined_log_id");
                int i31 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf2 = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    Long lValueOf3 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    Long lValueOf4 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                    Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i32 = i31;
                    if (cursorC.isNull(i32)) {
                        int i33 = iD15;
                        i = iD;
                        i2 = i33;
                        lValueOf = null;
                    } else {
                        int i34 = iD15;
                        i = iD;
                        i2 = i34;
                        lValueOf = Long.valueOf(cursorC.getLong(i32));
                    }
                    if (cursorC.isNull(i2)) {
                        int i35 = iD16;
                        i3 = i2;
                        i4 = i35;
                        l = null;
                    } else {
                        Long lValueOf5 = Long.valueOf(cursorC.getLong(i2));
                        int i36 = iD16;
                        i3 = i2;
                        i4 = i36;
                        l = lValueOf5;
                    }
                    if (cursorC.isNull(i4)) {
                        int i37 = iD17;
                        i5 = i4;
                        i6 = i37;
                        num = null;
                    } else {
                        Integer numValueOf2 = Integer.valueOf(cursorC.getInt(i4));
                        int i38 = iD17;
                        i5 = i4;
                        i6 = i38;
                        num = numValueOf2;
                    }
                    if (cursorC.isNull(i6)) {
                        int i39 = iD18;
                        i7 = i6;
                        i8 = i39;
                        str = null;
                    } else {
                        String string9 = cursorC.getString(i6);
                        int i40 = iD18;
                        i7 = i6;
                        i8 = i40;
                        str = string9;
                    }
                    Integer numValueOf3 = cursorC.isNull(i8) ? null : Integer.valueOf(cursorC.getInt(i8));
                    if (numValueOf3 == null) {
                        int i41 = iD19;
                        i9 = i8;
                        i10 = i41;
                        boolValueOf = null;
                    } else {
                        int i42 = iD19;
                        i9 = i8;
                        i10 = i42;
                        boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    if (cursorC.isNull(i10)) {
                        int i43 = iD20;
                        i11 = i10;
                        i12 = i43;
                        str2 = null;
                    } else {
                        String string10 = cursorC.getString(i10);
                        int i44 = iD20;
                        i11 = i10;
                        i12 = i44;
                        str2 = string10;
                    }
                    if (cursorC.isNull(i12)) {
                        int i45 = iD21;
                        i13 = i12;
                        i14 = i45;
                        num2 = null;
                    } else {
                        Integer numValueOf4 = Integer.valueOf(cursorC.getInt(i12));
                        int i46 = iD21;
                        i13 = i12;
                        i14 = i46;
                        num2 = numValueOf4;
                    }
                    if (cursorC.isNull(i14)) {
                        int i47 = iD22;
                        i15 = i14;
                        i16 = i47;
                        l2 = null;
                    } else {
                        Long lValueOf6 = Long.valueOf(cursorC.getLong(i14));
                        int i48 = iD22;
                        i15 = i14;
                        i16 = i48;
                        l2 = lValueOf6;
                    }
                    if (cursorC.isNull(i16)) {
                        int i49 = iD23;
                        i17 = i16;
                        i18 = i49;
                        l3 = null;
                    } else {
                        Long lValueOf7 = Long.valueOf(cursorC.getLong(i16));
                        int i50 = iD23;
                        i17 = i16;
                        i18 = i50;
                        l3 = lValueOf7;
                    }
                    if (cursorC.isNull(i18)) {
                        int i51 = iD24;
                        i19 = i18;
                        i20 = i51;
                        str3 = null;
                    } else {
                        String string11 = cursorC.getString(i18);
                        int i52 = iD24;
                        i19 = i18;
                        i20 = i52;
                        str3 = string11;
                    }
                    if (cursorC.isNull(i20)) {
                        int i53 = iD25;
                        i21 = i20;
                        i22 = i53;
                        l4 = null;
                    } else {
                        Long lValueOf8 = Long.valueOf(cursorC.getLong(i20));
                        int i54 = iD25;
                        i21 = i20;
                        i22 = i54;
                        l4 = lValueOf8;
                    }
                    if (cursorC.isNull(i22)) {
                        int i55 = iD26;
                        i23 = i22;
                        i24 = i55;
                        str4 = null;
                    } else {
                        String string12 = cursorC.getString(i22);
                        int i56 = iD26;
                        i23 = i22;
                        i24 = i56;
                        str4 = string12;
                    }
                    if (cursorC.isNull(i24)) {
                        int i57 = iD27;
                        i25 = i24;
                        i26 = i57;
                        str5 = null;
                    } else {
                        String string13 = cursorC.getString(i24);
                        int i58 = iD27;
                        i25 = i24;
                        i26 = i58;
                        str5 = string13;
                    }
                    if (cursorC.isNull(i26)) {
                        int i59 = iD28;
                        i27 = i26;
                        i28 = i59;
                        str6 = null;
                    } else {
                        String string14 = cursorC.getString(i26);
                        int i60 = iD28;
                        i27 = i26;
                        i28 = i60;
                        str6 = string14;
                    }
                    if (cursorC.isNull(i28)) {
                        int i61 = iD29;
                        i29 = i28;
                        i30 = i61;
                        l5 = null;
                    } else {
                        Long lValueOf9 = Long.valueOf(cursorC.getLong(i28));
                        int i62 = iD29;
                        i29 = i28;
                        i30 = i62;
                        l5 = lValueOf9;
                    }
                    int i63 = i30;
                    arrayList.add(new ChatRoomEntity(lValueOf2, j, string, string2, string3, lValueOf3, string4, lValueOf4, numValueOf, string5, string6, string7, string8, lValueOf, l, num, str, boolValueOf, str2, num2, l2, l3, str3, l4, str4, str5, str6, l5, cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30))));
                    iD = i;
                    iD15 = i3;
                    iD16 = i5;
                    iD17 = i7;
                    iD18 = i9;
                    iD19 = i11;
                    iD20 = i13;
                    iD21 = i15;
                    iD22 = i17;
                    iD23 = i19;
                    iD24 = i21;
                    iD25 = i23;
                    iD26 = i25;
                    iD27 = i27;
                    iD28 = i29;
                    iD29 = i63;
                    i31 = i32;
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    public C1630d(s5.s sVar) {
        this.b = sVar;
        this.c = new g(sVar);
        this.d = new h(sVar);
        this.e = new i(sVar);
        this.f = new j(sVar);
        this.g = new k(sVar);
    }

    public static List<Class<?>> x() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.AbstractC1628c
    public int a(long j2) {
        this.b.f();
        z5.l lVarB = this.f.b();
        lVarB.i1(1, j2);
        try {
            this.b.g();
            try {
                int iX = lVarB.X();
                this.b.K();
                return iX;
            } finally {
                this.b.m();
            }
        } finally {
            this.f.h(lVarB);
        }
    }

    @Override // as.AbstractC1628c
    public void b() {
        this.b.f();
        z5.l lVarB = this.e.b();
        try {
            this.b.g();
            try {
                lVarB.X();
                this.b.K();
            } finally {
                this.b.m();
            }
        } finally {
            this.e.h(lVarB);
        }
    }

    @Override // as.AbstractC1628c
    public Kw0.v<List<ChatRoomEntity>> c() {
        return s5.y.a(new m(s5.v.e("SELECT * FROM chat_rooms WHERE id != 0 ORDER BY last_updated_at DESC", 0)));
    }

    @Override // as.AbstractC1628c
    public List<ChatRoomEntity> d() throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        int i2;
        int i3;
        Long lValueOf;
        int i4;
        int i5;
        Long l2;
        int i6;
        int i7;
        Integer num;
        int i8;
        int i9;
        String str;
        int i10;
        int i11;
        Boolean boolValueOf;
        int i12;
        int i13;
        String str2;
        int i14;
        int i15;
        Integer num2;
        int i16;
        int i17;
        Long l3;
        int i18;
        int i19;
        Long l4;
        int i20;
        int i21;
        String str3;
        int i22;
        int i23;
        Long l5;
        int i24;
        int i25;
        String str4;
        int i26;
        int i27;
        String str5;
        int i28;
        int i29;
        String str6;
        int i30;
        int i31;
        Long l6;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_rooms WHERE id != 0 ORDER BY last_updated_at DESC", 0);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "members");
            iD5 = w5.a.d(cursorC, "active_member_ids");
            iD6 = w5.a.d(cursorC, "last_log_id");
            iD7 = w5.a.d(cursorC, "last_message");
            iD8 = w5.a.d(cursorC, "last_updated_at");
            iD9 = w5.a.d(cursorC, "unread_count");
            iD10 = w5.a.d(cursorC, "watermarks");
            iD11 = w5.a.d(cursorC, "temporary_message");
            iD12 = w5.a.d(cursorC, "v");
            iD13 = w5.a.d(cursorC, "ext");
            iD14 = w5.a.d(cursorC, "last_read_log_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "last_update_seen_id");
            int iD16 = w5.a.d(cursorC, "active_members_count");
            int iD17 = w5.a.d(cursorC, "meta");
            int iD18 = w5.a.d(cursorC, "is_hint");
            int iD19 = w5.a.d(cursorC, "private_meta");
            int iD20 = w5.a.d(cursorC, "last_chat_log_type");
            int iD21 = w5.a.d(cursorC, "schat_token");
            int iD22 = w5.a.d(cursorC, "last_skey_token");
            int iD23 = w5.a.d(cursorC, "last_pk_tokens");
            int iD24 = w5.a.d(cursorC, "link_id");
            int iD25 = w5.a.d(cursorC, "moim_meta");
            int iD26 = w5.a.d(cursorC, "invite_info");
            int iD27 = w5.a.d(cursorC, "blinded_member_ids");
            int iD28 = w5.a.d(cursorC, "mute_until_at");
            int iD29 = w5.a.d(cursorC, "last_joined_log_id");
            int i32 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf2 = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                Long lValueOf3 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                Long lValueOf4 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                int i33 = i32;
                if (cursorC.isNull(i33)) {
                    int i34 = iD15;
                    i2 = iD;
                    i3 = i34;
                    lValueOf = null;
                } else {
                    int i35 = iD15;
                    i2 = iD;
                    i3 = i35;
                    lValueOf = Long.valueOf(cursorC.getLong(i33));
                }
                if (cursorC.isNull(i3)) {
                    int i36 = iD16;
                    i4 = i3;
                    i5 = i36;
                    l2 = null;
                } else {
                    Long lValueOf5 = Long.valueOf(cursorC.getLong(i3));
                    int i37 = iD16;
                    i4 = i3;
                    i5 = i37;
                    l2 = lValueOf5;
                }
                if (cursorC.isNull(i5)) {
                    int i38 = iD17;
                    i6 = i5;
                    i7 = i38;
                    num = null;
                } else {
                    Integer numValueOf2 = Integer.valueOf(cursorC.getInt(i5));
                    int i39 = iD17;
                    i6 = i5;
                    i7 = i39;
                    num = numValueOf2;
                }
                if (cursorC.isNull(i7)) {
                    int i40 = iD18;
                    i8 = i7;
                    i9 = i40;
                    str = null;
                } else {
                    String string9 = cursorC.getString(i7);
                    int i41 = iD18;
                    i8 = i7;
                    i9 = i41;
                    str = string9;
                }
                Integer numValueOf3 = cursorC.isNull(i9) ? null : Integer.valueOf(cursorC.getInt(i9));
                if (numValueOf3 == null) {
                    int i42 = iD19;
                    i10 = i9;
                    i11 = i42;
                    boolValueOf = null;
                } else {
                    int i43 = iD19;
                    i10 = i9;
                    i11 = i43;
                    boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                if (cursorC.isNull(i11)) {
                    int i44 = iD20;
                    i12 = i11;
                    i13 = i44;
                    str2 = null;
                } else {
                    String string10 = cursorC.getString(i11);
                    int i45 = iD20;
                    i12 = i11;
                    i13 = i45;
                    str2 = string10;
                }
                if (cursorC.isNull(i13)) {
                    int i46 = iD21;
                    i14 = i13;
                    i15 = i46;
                    num2 = null;
                } else {
                    Integer numValueOf4 = Integer.valueOf(cursorC.getInt(i13));
                    int i47 = iD21;
                    i14 = i13;
                    i15 = i47;
                    num2 = numValueOf4;
                }
                if (cursorC.isNull(i15)) {
                    int i48 = iD22;
                    i16 = i15;
                    i17 = i48;
                    l3 = null;
                } else {
                    Long lValueOf6 = Long.valueOf(cursorC.getLong(i15));
                    int i49 = iD22;
                    i16 = i15;
                    i17 = i49;
                    l3 = lValueOf6;
                }
                if (cursorC.isNull(i17)) {
                    int i50 = iD23;
                    i18 = i17;
                    i19 = i50;
                    l4 = null;
                } else {
                    Long lValueOf7 = Long.valueOf(cursorC.getLong(i17));
                    int i51 = iD23;
                    i18 = i17;
                    i19 = i51;
                    l4 = lValueOf7;
                }
                if (cursorC.isNull(i19)) {
                    int i52 = iD24;
                    i20 = i19;
                    i21 = i52;
                    str3 = null;
                } else {
                    String string11 = cursorC.getString(i19);
                    int i53 = iD24;
                    i20 = i19;
                    i21 = i53;
                    str3 = string11;
                }
                if (cursorC.isNull(i21)) {
                    int i54 = iD25;
                    i22 = i21;
                    i23 = i54;
                    l5 = null;
                } else {
                    Long lValueOf8 = Long.valueOf(cursorC.getLong(i21));
                    int i55 = iD25;
                    i22 = i21;
                    i23 = i55;
                    l5 = lValueOf8;
                }
                if (cursorC.isNull(i23)) {
                    int i56 = iD26;
                    i24 = i23;
                    i25 = i56;
                    str4 = null;
                } else {
                    String string12 = cursorC.getString(i23);
                    int i57 = iD26;
                    i24 = i23;
                    i25 = i57;
                    str4 = string12;
                }
                if (cursorC.isNull(i25)) {
                    int i58 = iD27;
                    i26 = i25;
                    i27 = i58;
                    str5 = null;
                } else {
                    String string13 = cursorC.getString(i25);
                    int i59 = iD27;
                    i26 = i25;
                    i27 = i59;
                    str5 = string13;
                }
                if (cursorC.isNull(i27)) {
                    int i60 = iD28;
                    i28 = i27;
                    i29 = i60;
                    str6 = null;
                } else {
                    String string14 = cursorC.getString(i27);
                    int i61 = iD28;
                    i28 = i27;
                    i29 = i61;
                    str6 = string14;
                }
                if (cursorC.isNull(i29)) {
                    int i62 = iD29;
                    i30 = i29;
                    i31 = i62;
                    l6 = null;
                } else {
                    Long lValueOf9 = Long.valueOf(cursorC.getLong(i29));
                    int i63 = iD29;
                    i30 = i29;
                    i31 = i63;
                    l6 = lValueOf9;
                }
                int i64 = i31;
                arrayList.add(new ChatRoomEntity(lValueOf2, j2, string, string2, string3, lValueOf3, string4, lValueOf4, numValueOf, string5, string6, string7, string8, lValueOf, l2, num, str, boolValueOf, str2, num2, l3, l4, str3, l5, str4, str5, str6, l6, cursorC.isNull(i31) ? null : Long.valueOf(cursorC.getLong(i31))));
                iD = i2;
                iD15 = i4;
                iD16 = i6;
                iD17 = i8;
                iD18 = i10;
                iD19 = i12;
                iD20 = i14;
                iD21 = i16;
                iD22 = i18;
                iD23 = i20;
                iD24 = i22;
                iD25 = i24;
                iD26 = i26;
                iD27 = i28;
                iD28 = i30;
                iD29 = i64;
                i32 = i33;
            }
            cursorC.close();
            vVar.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1628c
    public List<ChatRoomEntity> e(int i2, int i3) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        int i4;
        int i5;
        Long lValueOf;
        int i6;
        int i7;
        Long l2;
        int i8;
        int i9;
        Integer num;
        int i10;
        int i11;
        String str;
        int i12;
        int i13;
        Boolean boolValueOf;
        int i14;
        int i15;
        String str2;
        int i16;
        int i17;
        Integer num2;
        int i18;
        int i19;
        Long l3;
        int i20;
        int i21;
        Long l4;
        int i22;
        int i23;
        String str3;
        int i24;
        int i25;
        Long l5;
        int i26;
        int i27;
        String str4;
        int i28;
        int i29;
        String str5;
        int i30;
        int i31;
        String str6;
        int i32;
        int i33;
        Long l6;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_rooms WHERE id != 0 ORDER BY last_updated_at DESC LIMIT ? OFFSET ?", 2);
        vVarE.i1(1, i2);
        vVarE.i1(2, i3);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "members");
            iD5 = w5.a.d(cursorC, "active_member_ids");
            iD6 = w5.a.d(cursorC, "last_log_id");
            iD7 = w5.a.d(cursorC, "last_message");
            iD8 = w5.a.d(cursorC, "last_updated_at");
            iD9 = w5.a.d(cursorC, "unread_count");
            iD10 = w5.a.d(cursorC, "watermarks");
            iD11 = w5.a.d(cursorC, "temporary_message");
            iD12 = w5.a.d(cursorC, "v");
            iD13 = w5.a.d(cursorC, "ext");
            iD14 = w5.a.d(cursorC, "last_read_log_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "last_update_seen_id");
            int iD16 = w5.a.d(cursorC, "active_members_count");
            int iD17 = w5.a.d(cursorC, "meta");
            int iD18 = w5.a.d(cursorC, "is_hint");
            int iD19 = w5.a.d(cursorC, "private_meta");
            int iD20 = w5.a.d(cursorC, "last_chat_log_type");
            int iD21 = w5.a.d(cursorC, "schat_token");
            int iD22 = w5.a.d(cursorC, "last_skey_token");
            int iD23 = w5.a.d(cursorC, "last_pk_tokens");
            int iD24 = w5.a.d(cursorC, "link_id");
            int iD25 = w5.a.d(cursorC, "moim_meta");
            int iD26 = w5.a.d(cursorC, "invite_info");
            int iD27 = w5.a.d(cursorC, "blinded_member_ids");
            int iD28 = w5.a.d(cursorC, "mute_until_at");
            int iD29 = w5.a.d(cursorC, "last_joined_log_id");
            int i34 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf2 = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                Long lValueOf3 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                Long lValueOf4 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                int i35 = i34;
                if (cursorC.isNull(i35)) {
                    int i36 = iD;
                    i4 = iD15;
                    i5 = i36;
                    lValueOf = null;
                } else {
                    int i37 = iD;
                    i4 = iD15;
                    i5 = i37;
                    lValueOf = Long.valueOf(cursorC.getLong(i35));
                }
                if (cursorC.isNull(i4)) {
                    int i38 = iD16;
                    i6 = i4;
                    i7 = i38;
                    l2 = null;
                } else {
                    Long lValueOf5 = Long.valueOf(cursorC.getLong(i4));
                    int i39 = iD16;
                    i6 = i4;
                    i7 = i39;
                    l2 = lValueOf5;
                }
                if (cursorC.isNull(i7)) {
                    int i40 = iD17;
                    i8 = i7;
                    i9 = i40;
                    num = null;
                } else {
                    Integer numValueOf2 = Integer.valueOf(cursorC.getInt(i7));
                    int i41 = iD17;
                    i8 = i7;
                    i9 = i41;
                    num = numValueOf2;
                }
                if (cursorC.isNull(i9)) {
                    int i42 = iD18;
                    i10 = i9;
                    i11 = i42;
                    str = null;
                } else {
                    String string9 = cursorC.getString(i9);
                    int i43 = iD18;
                    i10 = i9;
                    i11 = i43;
                    str = string9;
                }
                Integer numValueOf3 = cursorC.isNull(i11) ? null : Integer.valueOf(cursorC.getInt(i11));
                if (numValueOf3 == null) {
                    int i44 = iD19;
                    i12 = i11;
                    i13 = i44;
                    boolValueOf = null;
                } else {
                    int i45 = iD19;
                    i12 = i11;
                    i13 = i45;
                    boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                if (cursorC.isNull(i13)) {
                    int i46 = iD20;
                    i14 = i13;
                    i15 = i46;
                    str2 = null;
                } else {
                    String string10 = cursorC.getString(i13);
                    int i47 = iD20;
                    i14 = i13;
                    i15 = i47;
                    str2 = string10;
                }
                if (cursorC.isNull(i15)) {
                    int i48 = iD21;
                    i16 = i15;
                    i17 = i48;
                    num2 = null;
                } else {
                    Integer numValueOf4 = Integer.valueOf(cursorC.getInt(i15));
                    int i49 = iD21;
                    i16 = i15;
                    i17 = i49;
                    num2 = numValueOf4;
                }
                if (cursorC.isNull(i17)) {
                    int i50 = iD22;
                    i18 = i17;
                    i19 = i50;
                    l3 = null;
                } else {
                    Long lValueOf6 = Long.valueOf(cursorC.getLong(i17));
                    int i51 = iD22;
                    i18 = i17;
                    i19 = i51;
                    l3 = lValueOf6;
                }
                if (cursorC.isNull(i19)) {
                    int i52 = iD23;
                    i20 = i19;
                    i21 = i52;
                    l4 = null;
                } else {
                    Long lValueOf7 = Long.valueOf(cursorC.getLong(i19));
                    int i53 = iD23;
                    i20 = i19;
                    i21 = i53;
                    l4 = lValueOf7;
                }
                if (cursorC.isNull(i21)) {
                    int i54 = iD24;
                    i22 = i21;
                    i23 = i54;
                    str3 = null;
                } else {
                    String string11 = cursorC.getString(i21);
                    int i55 = iD24;
                    i22 = i21;
                    i23 = i55;
                    str3 = string11;
                }
                if (cursorC.isNull(i23)) {
                    int i56 = iD25;
                    i24 = i23;
                    i25 = i56;
                    l5 = null;
                } else {
                    Long lValueOf8 = Long.valueOf(cursorC.getLong(i23));
                    int i57 = iD25;
                    i24 = i23;
                    i25 = i57;
                    l5 = lValueOf8;
                }
                if (cursorC.isNull(i25)) {
                    int i58 = iD26;
                    i26 = i25;
                    i27 = i58;
                    str4 = null;
                } else {
                    String string12 = cursorC.getString(i25);
                    int i59 = iD26;
                    i26 = i25;
                    i27 = i59;
                    str4 = string12;
                }
                if (cursorC.isNull(i27)) {
                    int i60 = iD27;
                    i28 = i27;
                    i29 = i60;
                    str5 = null;
                } else {
                    String string13 = cursorC.getString(i27);
                    int i61 = iD27;
                    i28 = i27;
                    i29 = i61;
                    str5 = string13;
                }
                if (cursorC.isNull(i29)) {
                    int i62 = iD28;
                    i30 = i29;
                    i31 = i62;
                    str6 = null;
                } else {
                    String string14 = cursorC.getString(i29);
                    int i63 = iD28;
                    i30 = i29;
                    i31 = i63;
                    str6 = string14;
                }
                if (cursorC.isNull(i31)) {
                    int i64 = iD29;
                    i32 = i31;
                    i33 = i64;
                    l6 = null;
                } else {
                    Long lValueOf9 = Long.valueOf(cursorC.getLong(i31));
                    int i65 = iD29;
                    i32 = i31;
                    i33 = i65;
                    l6 = lValueOf9;
                }
                int i66 = i33;
                arrayList.add(new ChatRoomEntity(lValueOf2, j2, string, string2, string3, lValueOf3, string4, lValueOf4, numValueOf, string5, string6, string7, string8, lValueOf, l2, num, str, boolValueOf, str2, num2, l3, l4, str3, l5, str4, str5, str6, l6, cursorC.isNull(i33) ? null : Long.valueOf(cursorC.getLong(i33))));
                iD = i5;
                iD15 = i6;
                iD16 = i8;
                iD17 = i10;
                iD18 = i12;
                iD19 = i14;
                iD20 = i16;
                iD21 = i18;
                iD22 = i20;
                iD23 = i22;
                iD24 = i24;
                iD25 = i26;
                iD26 = i28;
                iD27 = i30;
                iD28 = i32;
                iD29 = i66;
                i34 = i35;
            }
            cursorC.close();
            vVar.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1628c
    public Object f(Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT count(*) FROM chat_rooms WHERE id != 0", 0);
        return androidx.room.a.b(this.b, false, w5.b.a(), new n(vVarE), continuation);
    }

    @Override // as.AbstractC1628c
    public uy0.g<List<ChatRoomEntity>> g() {
        return androidx.room.a.a(this.b, false, new String[]{"chat_rooms"}, new o(s5.v.e("SELECT * FROM chat_rooms WHERE id != 0 ORDER BY last_updated_at DESC", 0)));
    }

    @Override // as.AbstractC1628c
    public ChatRoomEntity h(long j2) throws Throwable {
        s5.v vVar;
        ChatRoomEntity chatRoomEntity;
        Boolean boolValueOf;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_rooms WHERE id =?", 1);
        vVarE.i1(1, j2);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "members");
            int iD5 = w5.a.d(cursorC, "active_member_ids");
            int iD6 = w5.a.d(cursorC, "last_log_id");
            int iD7 = w5.a.d(cursorC, "last_message");
            int iD8 = w5.a.d(cursorC, "last_updated_at");
            int iD9 = w5.a.d(cursorC, "unread_count");
            int iD10 = w5.a.d(cursorC, "watermarks");
            int iD11 = w5.a.d(cursorC, "temporary_message");
            int iD12 = w5.a.d(cursorC, "v");
            int iD13 = w5.a.d(cursorC, "ext");
            int iD14 = w5.a.d(cursorC, "last_read_log_id");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "last_update_seen_id");
                int iD16 = w5.a.d(cursorC, "active_members_count");
                int iD17 = w5.a.d(cursorC, "meta");
                int iD18 = w5.a.d(cursorC, "is_hint");
                int iD19 = w5.a.d(cursorC, "private_meta");
                int iD20 = w5.a.d(cursorC, "last_chat_log_type");
                int iD21 = w5.a.d(cursorC, "schat_token");
                int iD22 = w5.a.d(cursorC, "last_skey_token");
                int iD23 = w5.a.d(cursorC, "last_pk_tokens");
                int iD24 = w5.a.d(cursorC, "link_id");
                int iD25 = w5.a.d(cursorC, "moim_meta");
                int iD26 = w5.a.d(cursorC, "invite_info");
                int iD27 = w5.a.d(cursorC, "blinded_member_ids");
                int iD28 = w5.a.d(cursorC, "mute_until_at");
                int iD29 = w5.a.d(cursorC, "last_joined_log_id");
                if (cursorC.moveToFirst()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j3 = cursorC.getLong(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    Long lValueOf2 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    Long lValueOf3 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                    Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    Long lValueOf4 = cursorC.isNull(iD14) ? null : Long.valueOf(cursorC.getLong(iD14));
                    Long lValueOf5 = cursorC.isNull(iD15) ? null : Long.valueOf(cursorC.getLong(iD15));
                    Integer numValueOf2 = cursorC.isNull(iD16) ? null : Integer.valueOf(cursorC.getInt(iD16));
                    String string9 = cursorC.isNull(iD17) ? null : cursorC.getString(iD17);
                    Integer numValueOf3 = cursorC.isNull(iD18) ? null : Integer.valueOf(cursorC.getInt(iD18));
                    if (numValueOf3 == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    chatRoomEntity = new ChatRoomEntity(lValueOf, j3, string, string2, string3, lValueOf2, string4, lValueOf3, numValueOf, string5, string6, string7, string8, lValueOf4, lValueOf5, numValueOf2, string9, boolValueOf, cursorC.isNull(iD19) ? null : cursorC.getString(iD19), cursorC.isNull(iD20) ? null : Integer.valueOf(cursorC.getInt(iD20)), cursorC.isNull(iD21) ? null : Long.valueOf(cursorC.getLong(iD21)), cursorC.isNull(iD22) ? null : Long.valueOf(cursorC.getLong(iD22)), cursorC.isNull(iD23) ? null : cursorC.getString(iD23), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : cursorC.getString(iD25), cursorC.isNull(iD26) ? null : cursorC.getString(iD26), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.isNull(iD28) ? null : Long.valueOf(cursorC.getLong(iD28)), cursorC.isNull(iD29) ? null : Long.valueOf(cursorC.getLong(iD29)));
                } else {
                    chatRoomEntity = null;
                }
                cursorC.close();
                vVar.k();
                return chatRoomEntity;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1628c
    public ChatRoomEntity i(String str) throws Throwable {
        s5.v vVar;
        ChatRoomEntity chatRoomEntity;
        Boolean boolValueOf;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_rooms WHERE type = ? AND id > 0", 1);
        vVarE.S0(1, str);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "members");
            int iD5 = w5.a.d(cursorC, "active_member_ids");
            int iD6 = w5.a.d(cursorC, "last_log_id");
            int iD7 = w5.a.d(cursorC, "last_message");
            int iD8 = w5.a.d(cursorC, "last_updated_at");
            int iD9 = w5.a.d(cursorC, "unread_count");
            int iD10 = w5.a.d(cursorC, "watermarks");
            int iD11 = w5.a.d(cursorC, "temporary_message");
            int iD12 = w5.a.d(cursorC, "v");
            int iD13 = w5.a.d(cursorC, "ext");
            int iD14 = w5.a.d(cursorC, "last_read_log_id");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "last_update_seen_id");
                int iD16 = w5.a.d(cursorC, "active_members_count");
                int iD17 = w5.a.d(cursorC, "meta");
                int iD18 = w5.a.d(cursorC, "is_hint");
                int iD19 = w5.a.d(cursorC, "private_meta");
                int iD20 = w5.a.d(cursorC, "last_chat_log_type");
                int iD21 = w5.a.d(cursorC, "schat_token");
                int iD22 = w5.a.d(cursorC, "last_skey_token");
                int iD23 = w5.a.d(cursorC, "last_pk_tokens");
                int iD24 = w5.a.d(cursorC, "link_id");
                int iD25 = w5.a.d(cursorC, "moim_meta");
                int iD26 = w5.a.d(cursorC, "invite_info");
                int iD27 = w5.a.d(cursorC, "blinded_member_ids");
                int iD28 = w5.a.d(cursorC, "mute_until_at");
                int iD29 = w5.a.d(cursorC, "last_joined_log_id");
                if (cursorC.moveToFirst()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j2 = cursorC.getLong(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    Long lValueOf2 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    Long lValueOf3 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                    Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    Long lValueOf4 = cursorC.isNull(iD14) ? null : Long.valueOf(cursorC.getLong(iD14));
                    Long lValueOf5 = cursorC.isNull(iD15) ? null : Long.valueOf(cursorC.getLong(iD15));
                    Integer numValueOf2 = cursorC.isNull(iD16) ? null : Integer.valueOf(cursorC.getInt(iD16));
                    String string9 = cursorC.isNull(iD17) ? null : cursorC.getString(iD17);
                    Integer numValueOf3 = cursorC.isNull(iD18) ? null : Integer.valueOf(cursorC.getInt(iD18));
                    if (numValueOf3 == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    chatRoomEntity = new ChatRoomEntity(lValueOf, j2, string, string2, string3, lValueOf2, string4, lValueOf3, numValueOf, string5, string6, string7, string8, lValueOf4, lValueOf5, numValueOf2, string9, boolValueOf, cursorC.isNull(iD19) ? null : cursorC.getString(iD19), cursorC.isNull(iD20) ? null : Integer.valueOf(cursorC.getInt(iD20)), cursorC.isNull(iD21) ? null : Long.valueOf(cursorC.getLong(iD21)), cursorC.isNull(iD22) ? null : Long.valueOf(cursorC.getLong(iD22)), cursorC.isNull(iD23) ? null : cursorC.getString(iD23), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : cursorC.getString(iD25), cursorC.isNull(iD26) ? null : cursorC.getString(iD26), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.isNull(iD28) ? null : Long.valueOf(cursorC.getLong(iD28)), cursorC.isNull(iD29) ? null : Long.valueOf(cursorC.getLong(iD29)));
                } else {
                    chatRoomEntity = null;
                }
                cursorC.close();
                vVar.k();
                return chatRoomEntity;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1628c
    public Object j(Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT count(*) FROM chat_rooms WHERE id != 0 AND type NOT IN ('OD', 'OM')", 0);
        return androidx.room.a.b(this.b, false, w5.b.a(), new b(vVarE), continuation);
    }

    @Override // as.AbstractC1628c
    public uy0.g<List<ChatRoomEntity>> k() {
        return androidx.room.a.a(this.b, false, new String[]{"chat_rooms"}, new a(s5.v.e("SELECT * FROM chat_rooms WHERE id != 0 AND type NOT IN ('OD', 'OM') ORDER BY last_updated_at DESC", 0)));
    }

    @Override // as.AbstractC1628c
    public Object l(String str, Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_rooms WHERE type = ? ", 1);
        vVarE.S0(1, str);
        return androidx.room.a.b(this.b, false, w5.b.a(), new f(vVarE), continuation);
    }

    @Override // as.AbstractC1628c
    public Object m(long j2, Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_rooms WHERE id < ? AND id > 0", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.b(this.b, false, w5.b.a(), new l(vVarE), continuation);
    }

    @Override // as.AbstractC1628c
    public Object n(long j2, Continuation<? super ChatRoomEntity> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_rooms WHERE id =?", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.b(this.b, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.AbstractC1628c
    public Long o(long j2) {
        s5.v vVarE = s5.v.e("SELECT last_update_seen_id FROM chat_rooms WHERE id =?", 1);
        vVarE.i1(1, j2);
        this.b.f();
        Long lValueOf = null;
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                lValueOf = Long.valueOf(cursorC.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1628c
    public ChatRoomEntity p(long j2, String str) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        ChatRoomEntity chatRoomEntity;
        Boolean boolValueOf;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_rooms WHERE type IN ('OM') AND active_member_ids = ? AND link_id =? AND id < 0 ORDER BY id DESC", 2);
        vVarE.S0(1, str);
        vVarE.i1(2, j2);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "members");
            iD5 = w5.a.d(cursorC, "active_member_ids");
            iD6 = w5.a.d(cursorC, "last_log_id");
            iD7 = w5.a.d(cursorC, "last_message");
            iD8 = w5.a.d(cursorC, "last_updated_at");
            iD9 = w5.a.d(cursorC, "unread_count");
            iD10 = w5.a.d(cursorC, "watermarks");
            iD11 = w5.a.d(cursorC, "temporary_message");
            iD12 = w5.a.d(cursorC, "v");
            iD13 = w5.a.d(cursorC, "ext");
            iD14 = w5.a.d(cursorC, "last_read_log_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "last_update_seen_id");
            int iD16 = w5.a.d(cursorC, "active_members_count");
            int iD17 = w5.a.d(cursorC, "meta");
            int iD18 = w5.a.d(cursorC, "is_hint");
            int iD19 = w5.a.d(cursorC, "private_meta");
            int iD20 = w5.a.d(cursorC, "last_chat_log_type");
            int iD21 = w5.a.d(cursorC, "schat_token");
            int iD22 = w5.a.d(cursorC, "last_skey_token");
            int iD23 = w5.a.d(cursorC, "last_pk_tokens");
            int iD24 = w5.a.d(cursorC, "link_id");
            int iD25 = w5.a.d(cursorC, "moim_meta");
            int iD26 = w5.a.d(cursorC, "invite_info");
            int iD27 = w5.a.d(cursorC, "blinded_member_ids");
            int iD28 = w5.a.d(cursorC, "mute_until_at");
            int iD29 = w5.a.d(cursorC, "last_joined_log_id");
            if (cursorC.moveToFirst()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j3 = cursorC.getLong(iD2);
                String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                Long lValueOf2 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                Long lValueOf3 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                Long lValueOf4 = cursorC.isNull(iD14) ? null : Long.valueOf(cursorC.getLong(iD14));
                Long lValueOf5 = cursorC.isNull(iD15) ? null : Long.valueOf(cursorC.getLong(iD15));
                Integer numValueOf2 = cursorC.isNull(iD16) ? null : Integer.valueOf(cursorC.getInt(iD16));
                String string9 = cursorC.isNull(iD17) ? null : cursorC.getString(iD17);
                Integer numValueOf3 = cursorC.isNull(iD18) ? null : Integer.valueOf(cursorC.getInt(iD18));
                if (numValueOf3 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                chatRoomEntity = new ChatRoomEntity(lValueOf, j3, string, string2, string3, lValueOf2, string4, lValueOf3, numValueOf, string5, string6, string7, string8, lValueOf4, lValueOf5, numValueOf2, string9, boolValueOf, cursorC.isNull(iD19) ? null : cursorC.getString(iD19), cursorC.isNull(iD20) ? null : Integer.valueOf(cursorC.getInt(iD20)), cursorC.isNull(iD21) ? null : Long.valueOf(cursorC.getLong(iD21)), cursorC.isNull(iD22) ? null : Long.valueOf(cursorC.getLong(iD22)), cursorC.isNull(iD23) ? null : cursorC.getString(iD23), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : cursorC.getString(iD25), cursorC.isNull(iD26) ? null : cursorC.getString(iD26), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.isNull(iD28) ? null : Long.valueOf(cursorC.getLong(iD28)), cursorC.isNull(iD29) ? null : Long.valueOf(cursorC.getLong(iD29)));
            } else {
                chatRoomEntity = null;
            }
            cursorC.close();
            vVar.k();
            return chatRoomEntity;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1628c
    public ChatRoomEntity q(String str, String str2, String str3) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        ChatRoomEntity chatRoomEntity;
        Boolean boolValueOf;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_rooms WHERE TYPE IN (?, ?) AND active_member_ids = ? ORDER BY id DESC", 3);
        vVarE.S0(1, str);
        vVarE.S0(2, str2);
        vVarE.S0(3, str3);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "members");
            iD5 = w5.a.d(cursorC, "active_member_ids");
            iD6 = w5.a.d(cursorC, "last_log_id");
            iD7 = w5.a.d(cursorC, "last_message");
            iD8 = w5.a.d(cursorC, "last_updated_at");
            iD9 = w5.a.d(cursorC, "unread_count");
            iD10 = w5.a.d(cursorC, "watermarks");
            iD11 = w5.a.d(cursorC, "temporary_message");
            iD12 = w5.a.d(cursorC, "v");
            iD13 = w5.a.d(cursorC, "ext");
            iD14 = w5.a.d(cursorC, "last_read_log_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "last_update_seen_id");
            int iD16 = w5.a.d(cursorC, "active_members_count");
            int iD17 = w5.a.d(cursorC, "meta");
            int iD18 = w5.a.d(cursorC, "is_hint");
            int iD19 = w5.a.d(cursorC, "private_meta");
            int iD20 = w5.a.d(cursorC, "last_chat_log_type");
            int iD21 = w5.a.d(cursorC, "schat_token");
            int iD22 = w5.a.d(cursorC, "last_skey_token");
            int iD23 = w5.a.d(cursorC, "last_pk_tokens");
            int iD24 = w5.a.d(cursorC, "link_id");
            int iD25 = w5.a.d(cursorC, "moim_meta");
            int iD26 = w5.a.d(cursorC, "invite_info");
            int iD27 = w5.a.d(cursorC, "blinded_member_ids");
            int iD28 = w5.a.d(cursorC, "mute_until_at");
            int iD29 = w5.a.d(cursorC, "last_joined_log_id");
            if (cursorC.moveToFirst()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                Long lValueOf2 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                Long lValueOf3 = cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8));
                Integer numValueOf = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                String string5 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                String string6 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                Long lValueOf4 = cursorC.isNull(iD14) ? null : Long.valueOf(cursorC.getLong(iD14));
                Long lValueOf5 = cursorC.isNull(iD15) ? null : Long.valueOf(cursorC.getLong(iD15));
                Integer numValueOf2 = cursorC.isNull(iD16) ? null : Integer.valueOf(cursorC.getInt(iD16));
                String string9 = cursorC.isNull(iD17) ? null : cursorC.getString(iD17);
                Integer numValueOf3 = cursorC.isNull(iD18) ? null : Integer.valueOf(cursorC.getInt(iD18));
                if (numValueOf3 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                chatRoomEntity = new ChatRoomEntity(lValueOf, j2, string, string2, string3, lValueOf2, string4, lValueOf3, numValueOf, string5, string6, string7, string8, lValueOf4, lValueOf5, numValueOf2, string9, boolValueOf, cursorC.isNull(iD19) ? null : cursorC.getString(iD19), cursorC.isNull(iD20) ? null : Integer.valueOf(cursorC.getInt(iD20)), cursorC.isNull(iD21) ? null : Long.valueOf(cursorC.getLong(iD21)), cursorC.isNull(iD22) ? null : Long.valueOf(cursorC.getLong(iD22)), cursorC.isNull(iD23) ? null : cursorC.getString(iD23), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : cursorC.getString(iD25), cursorC.isNull(iD26) ? null : cursorC.getString(iD26), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.isNull(iD28) ? null : Long.valueOf(cursorC.getLong(iD28)), cursorC.isNull(iD29) ? null : Long.valueOf(cursorC.getLong(iD29)));
            } else {
                chatRoomEntity = null;
            }
            cursorC.close();
            vVar.k();
            return chatRoomEntity;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1628c
    public Object r(Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT count(*) FROM chat_rooms WHERE id != 0 AND type IN ('OD', 'OM')", 0);
        return androidx.room.a.b(this.b, false, w5.b.a(), new CallableC0209d(vVarE), continuation);
    }

    @Override // as.AbstractC1628c
    public uy0.g<List<ChatRoomEntity>> s() {
        return androidx.room.a.a(this.b, false, new String[]{"chat_rooms"}, new c(s5.v.e("SELECT * FROM chat_rooms WHERE id != 0 AND type IN ('OD', 'OM') ORDER BY last_updated_at DESC", 0)));
    }

    @Override // as.AbstractC1628c
    public void t(ChatRoomEntity chatRoomEntity) {
        this.b.f();
        this.b.g();
        try {
            this.c.k(chatRoomEntity);
            this.b.K();
        } finally {
            this.b.m();
        }
    }

    @Override // as.AbstractC1628c
    public void u() {
        this.b.f();
        z5.l lVarB = this.e.b();
        try {
            this.b.g();
            try {
                lVarB.X();
                this.b.K();
            } finally {
                this.b.m();
            }
        } finally {
            this.e.h(lVarB);
        }
    }

    @Override // as.AbstractC1628c
    public void v(long j2, String str) {
        this.b.f();
        z5.l lVarB = this.g.b();
        lVarB.S0(1, str);
        lVarB.i1(2, j2);
        try {
            this.b.g();
            try {
                lVarB.X();
                this.b.K();
            } finally {
                this.b.m();
            }
        } finally {
            this.g.h(lVarB);
        }
    }
}
