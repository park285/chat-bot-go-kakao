package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.ChatRoomEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ChatRoomDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class r implements InterfaceC1691q {
    public final s5.s a;
    public final s5.B b;

    /* JADX INFO: compiled from: ChatRoomDao_Impl.java */
    public class a extends s5.B {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_rooms";
        }
    }

    public r(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1691q
    public int a() {
        s5.v vVarE = s5.v.e("SELECT COUNT(*) FROM chat_rooms", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.InterfaceC1691q
    public List<ChatRoomEntity> b(List<String> list) throws Throwable {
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
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM chat_rooms WHERE type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<String> it = list.iterator();
        int i31 = 1;
        while (it.hasNext()) {
            vVarE.S0(i31, it.next());
            i31++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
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
                int i33 = i32;
                if (cursorC.isNull(i33)) {
                    int i34 = iD15;
                    i = iD;
                    i2 = i34;
                    lValueOf = null;
                } else {
                    int i35 = iD15;
                    i = iD;
                    i2 = i35;
                    lValueOf = Long.valueOf(cursorC.getLong(i33));
                }
                if (cursorC.isNull(i2)) {
                    int i36 = iD16;
                    i3 = i2;
                    i4 = i36;
                    l = null;
                } else {
                    Long lValueOf5 = Long.valueOf(cursorC.getLong(i2));
                    int i37 = iD16;
                    i3 = i2;
                    i4 = i37;
                    l = lValueOf5;
                }
                if (cursorC.isNull(i4)) {
                    int i38 = iD17;
                    i5 = i4;
                    i6 = i38;
                    num = null;
                } else {
                    Integer numValueOf2 = Integer.valueOf(cursorC.getInt(i4));
                    int i39 = iD17;
                    i5 = i4;
                    i6 = i39;
                    num = numValueOf2;
                }
                if (cursorC.isNull(i6)) {
                    int i40 = iD18;
                    i7 = i6;
                    i8 = i40;
                    str = null;
                } else {
                    String string9 = cursorC.getString(i6);
                    int i41 = iD18;
                    i7 = i6;
                    i8 = i41;
                    str = string9;
                }
                Integer numValueOf3 = cursorC.isNull(i8) ? null : Integer.valueOf(cursorC.getInt(i8));
                if (numValueOf3 == null) {
                    int i42 = iD19;
                    i9 = i8;
                    i10 = i42;
                    boolValueOf = null;
                } else {
                    int i43 = iD19;
                    i9 = i8;
                    i10 = i43;
                    boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                if (cursorC.isNull(i10)) {
                    int i44 = iD20;
                    i11 = i10;
                    i12 = i44;
                    str2 = null;
                } else {
                    String string10 = cursorC.getString(i10);
                    int i45 = iD20;
                    i11 = i10;
                    i12 = i45;
                    str2 = string10;
                }
                if (cursorC.isNull(i12)) {
                    int i46 = iD21;
                    i13 = i12;
                    i14 = i46;
                    num2 = null;
                } else {
                    Integer numValueOf4 = Integer.valueOf(cursorC.getInt(i12));
                    int i47 = iD21;
                    i13 = i12;
                    i14 = i47;
                    num2 = numValueOf4;
                }
                if (cursorC.isNull(i14)) {
                    int i48 = iD22;
                    i15 = i14;
                    i16 = i48;
                    l2 = null;
                } else {
                    Long lValueOf6 = Long.valueOf(cursorC.getLong(i14));
                    int i49 = iD22;
                    i15 = i14;
                    i16 = i49;
                    l2 = lValueOf6;
                }
                if (cursorC.isNull(i16)) {
                    int i50 = iD23;
                    i17 = i16;
                    i18 = i50;
                    l3 = null;
                } else {
                    Long lValueOf7 = Long.valueOf(cursorC.getLong(i16));
                    int i51 = iD23;
                    i17 = i16;
                    i18 = i51;
                    l3 = lValueOf7;
                }
                if (cursorC.isNull(i18)) {
                    int i52 = iD24;
                    i19 = i18;
                    i20 = i52;
                    str3 = null;
                } else {
                    String string11 = cursorC.getString(i18);
                    int i53 = iD24;
                    i19 = i18;
                    i20 = i53;
                    str3 = string11;
                }
                if (cursorC.isNull(i20)) {
                    int i54 = iD25;
                    i21 = i20;
                    i22 = i54;
                    l4 = null;
                } else {
                    Long lValueOf8 = Long.valueOf(cursorC.getLong(i20));
                    int i55 = iD25;
                    i21 = i20;
                    i22 = i55;
                    l4 = lValueOf8;
                }
                if (cursorC.isNull(i22)) {
                    int i56 = iD26;
                    i23 = i22;
                    i24 = i56;
                    str4 = null;
                } else {
                    String string12 = cursorC.getString(i22);
                    int i57 = iD26;
                    i23 = i22;
                    i24 = i57;
                    str4 = string12;
                }
                if (cursorC.isNull(i24)) {
                    int i58 = iD27;
                    i25 = i24;
                    i26 = i58;
                    str5 = null;
                } else {
                    String string13 = cursorC.getString(i24);
                    int i59 = iD27;
                    i25 = i24;
                    i26 = i59;
                    str5 = string13;
                }
                if (cursorC.isNull(i26)) {
                    int i60 = iD28;
                    i27 = i26;
                    i28 = i60;
                    str6 = null;
                } else {
                    String string14 = cursorC.getString(i26);
                    int i61 = iD28;
                    i27 = i26;
                    i28 = i61;
                    str6 = string14;
                }
                if (cursorC.isNull(i28)) {
                    int i62 = iD29;
                    i29 = i28;
                    i30 = i62;
                    l5 = null;
                } else {
                    Long lValueOf9 = Long.valueOf(cursorC.getLong(i28));
                    int i63 = iD29;
                    i29 = i28;
                    i30 = i63;
                    l5 = lValueOf9;
                }
                int i64 = i30;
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
}
