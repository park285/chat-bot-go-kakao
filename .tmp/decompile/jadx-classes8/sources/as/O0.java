package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TalkChannelDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O0 extends E0 {
    public final s5.s a;
    public final s5.j<cs.p> b;
    public final s5.i<cs.p> c;
    public final s5.B d;
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;
    public final s5.B h;
    public final s5.B i;
    public final s5.B j;
    public final s5.B k;
    public final s5.B l;
    public final s5.B m;
    public final s5.B n;
    public final s5.B o;
    public final s5.B p;
    public final s5.B q;
    public final s5.B r;
    public final s5.B s;
    public final s5.B t;
    public final s5.B u;
    public final s5.B v;
    public final s5.B w;

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class A implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public A(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorC.getLong(0)));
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

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class B extends s5.B {
        public B(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM friends";
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public C(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorC.getLong(0)));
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

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class D implements Callable<Map<Long, Long>> {
        public final /* synthetic */ s5.v C;

        public D(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Long, Long> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "account_id");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (cursorC.moveToNext()) {
                    Long lValueOf = Long.valueOf(cursorC.getLong(iD));
                    if (cursorC.isNull(iD2)) {
                        linkedHashMap.put(lValueOf, null);
                    } else {
                        Long lValueOf2 = Long.valueOf(cursorC.getLong(iD2));
                        if (!linkedHashMap.containsKey(lValueOf)) {
                            linkedHashMap.put(lValueOf, lValueOf2);
                        }
                    }
                }
                cursorC.close();
                this.C.k();
                return linkedHashMap;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class E implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public E(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class F implements Callable<List<cs.p>> {
        public final /* synthetic */ s5.v C;

        public F(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.p> call() throws Exception {
            F f;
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
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "contact_id");
                iD3 = w5.a.d(cursorC, "id");
                iD4 = w5.a.d(cursorC, "type");
                iD5 = w5.a.d(cursorC, "uuid");
                iD6 = w5.a.d(cursorC, "phone_number");
                iD7 = w5.a.d(cursorC, "raw_phone_number");
                iD8 = w5.a.d(cursorC, "name");
                iD9 = w5.a.d(cursorC, "phonetic_name");
                iD10 = w5.a.d(cursorC, "profile_image_url");
                iD11 = w5.a.d(cursorC, "full_profile_image_url");
                iD12 = w5.a.d(cursorC, "original_profile_image_url");
                iD13 = w5.a.d(cursorC, "status_message");
                iD14 = w5.a.d(cursorC, "chat_id");
            } catch (Throwable th) {
                th = th;
                f = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "brand_new");
                int iD16 = w5.a.d(cursorC, "blocked");
                int iD17 = w5.a.d(cursorC, "favorite");
                int iD18 = w5.a.d(cursorC, "position");
                int iD19 = w5.a.d(cursorC, "v");
                int iD20 = w5.a.d(cursorC, "board_v");
                int iD21 = w5.a.d(cursorC, "ext");
                int iD22 = w5.a.d(cursorC, "nick_name");
                int iD23 = w5.a.d(cursorC, "user_type");
                int iD24 = w5.a.d(cursorC, "story_user_id");
                int iD25 = w5.a.d(cursorC, "account_id");
                int iD26 = w5.a.d(cursorC, "linked_services");
                int iD27 = w5.a.d(cursorC, "hidden");
                int iD28 = w5.a.d(cursorC, "purged");
                int iD29 = w5.a.d(cursorC, "suspended");
                int iD30 = w5.a.d(cursorC, "member_type");
                int iD31 = w5.a.d(cursorC, "involved_chat_ids");
                int iD32 = w5.a.d(cursorC, "contact_name");
                int iD33 = w5.a.d(cursorC, "enc");
                int iD34 = w5.a.d(cursorC, "created_at");
                int iD35 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD36 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD37 = w5.a.d(cursorC, "status_action_token");
                int iD38 = w5.a.d(cursorC, "access_permit");
                int iD39 = w5.a.d(cursorC, "suspected_impostor");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    Long lValueOf2 = cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2));
                    Long lValueOf3 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    int i2 = cursorC.getInt(iD4);
                    String string = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string2 = cursorC.getString(iD6);
                    String string3 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string4 = cursorC.getString(iD8);
                    String string5 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    String string6 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string9 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i3 = i;
                    long j = cursorC.getLong(i3);
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    boolean z2 = cursorC.getInt(i6) != 0;
                    iD16 = i6;
                    int i7 = iD17;
                    boolean z3 = cursorC.getInt(i7) != 0;
                    iD17 = i7;
                    int i8 = iD18;
                    int i9 = cursorC.getInt(i8);
                    iD18 = i8;
                    int i10 = iD19;
                    String string10 = cursorC.isNull(i10) ? null : cursorC.getString(i10);
                    iD19 = i10;
                    int i11 = iD20;
                    String string11 = cursorC.isNull(i11) ? null : cursorC.getString(i11);
                    iD20 = i11;
                    int i12 = iD21;
                    String string12 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string13 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    int i15 = cursorC.getInt(i14);
                    iD23 = i14;
                    int i16 = iD24;
                    Long lValueOf4 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD24 = i16;
                    int i17 = iD25;
                    Long lValueOf5 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD25 = i17;
                    int i18 = iD26;
                    String string14 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD26 = i18;
                    int i19 = iD27;
                    boolean z4 = cursorC.getInt(i19) != 0;
                    iD27 = i19;
                    int i20 = iD28;
                    boolean z5 = cursorC.getInt(i20) != 0;
                    iD28 = i20;
                    int i21 = iD29;
                    boolean z6 = cursorC.getInt(i21) != 0;
                    iD29 = i21;
                    int i22 = iD30;
                    int i23 = cursorC.getInt(i22);
                    iD30 = i22;
                    int i24 = iD31;
                    String string15 = cursorC.isNull(i24) ? null : cursorC.getString(i24);
                    iD31 = i24;
                    int i25 = iD32;
                    String string16 = cursorC.isNull(i25) ? null : cursorC.getString(i25);
                    iD32 = i25;
                    int i26 = iD33;
                    Integer numValueOf = cursorC.isNull(i26) ? null : Integer.valueOf(cursorC.getInt(i26));
                    iD33 = i26;
                    int i27 = iD34;
                    Long lValueOf6 = cursorC.isNull(i27) ? null : Long.valueOf(cursorC.getLong(i27));
                    iD34 = i27;
                    int i28 = iD35;
                    Long lValueOf7 = cursorC.isNull(i28) ? null : Long.valueOf(cursorC.getLong(i28));
                    iD35 = i28;
                    int i29 = iD36;
                    Long lValueOf8 = cursorC.isNull(i29) ? null : Long.valueOf(cursorC.getLong(i29));
                    iD36 = i29;
                    int i30 = iD37;
                    Long lValueOf9 = cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30));
                    iD37 = i30;
                    int i31 = iD38;
                    String string17 = cursorC.isNull(i31) ? null : cursorC.getString(i31);
                    iD38 = i31;
                    int i32 = iD39;
                    iD39 = i32;
                    arrayList.add(new cs.p(lValueOf, lValueOf2, lValueOf3, i2, string, string2, string3, string4, string5, string6, string7, string8, string9, j, z, z2, z3, i9, string10, string11, string12, string13, i15, lValueOf4, lValueOf5, string14, z4, z5, z6, i23, string15, string16, numValueOf, lValueOf6, lValueOf7, lValueOf8, lValueOf9, string17, cursorC.getInt(i32) != 0));
                    iD = i4;
                    i = i3;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                f = this;
                cursorC.close();
                f.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class G implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public G(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class H implements Callable<List<EncryptedTalkChannel>> {
        public final /* synthetic */ s5.v C;

        public H(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<EncryptedTalkChannel> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(0) ? null : Long.valueOf(cursorC.getLong(0));
                    String string = cursorC.getString(1);
                    String string2 = cursorC.isNull(2) ? null : cursorC.getString(2);
                    String string3 = cursorC.isNull(3) ? null : cursorC.getString(3);
                    String string4 = cursorC.isNull(4) ? null : cursorC.getString(4);
                    String string5 = cursorC.isNull(5) ? null : cursorC.getString(5);
                    long j = cursorC.getLong(6);
                    int i = cursorC.getInt(7);
                    int i2 = cursorC.getInt(8);
                    Long lValueOf2 = cursorC.isNull(9) ? null : Long.valueOf(cursorC.getLong(9));
                    String string6 = cursorC.isNull(10) ? null : cursorC.getString(10);
                    String string7 = cursorC.isNull(11) ? null : cursorC.getString(11);
                    boolean z = cursorC.getInt(12) != 0;
                    boolean z2 = cursorC.getInt(13) != 0;
                    boolean z3 = cursorC.getInt(14) != 0;
                    arrayList.add(new EncryptedTalkChannel(lValueOf2, cursorC.getInt(15) != 0, j, cursorC.getInt(19), cursorC.isNull(18) ? null : cursorC.getString(18), cursorC.getInt(16) != 0, string3, z2, string7, string, string4, string2, z3, i2, string5, z, lValueOf, i, string6, cursorC.isNull(17) ? null : cursorC.getString(17)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class I implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public I(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class J extends s5.B {
        public J(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET brand_new = 0 WHERE brand_new = 1 AND created_at <= ?";
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class K implements Callable<Unit> {
        public final /* synthetic */ long[] C;

        public K(long[] jArr) {
            this.C = jArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM friends WHERE user_type IN (1, 2) AND id In (");
            w5.e.a(sbB, this.C.length);
            sbB.append(")");
            z5.l lVarJ = O0.this.a.j(sbB.toString());
            int i = 1;
            for (long j : this.C) {
                lVarJ.i1(i, j);
                i++;
            }
            O0.this.a.g();
            try {
                lVarJ.X();
                O0.this.a.K();
                return Unit.a;
            } finally {
                O0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class L implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ boolean D;

        public L(List list, boolean z) {
            this.C = list;
            this.D = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE friends SET brand_new = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = O0.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D ? 1L : 0L);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            O0.this.a.g();
            try {
                lVarJ.X();
                O0.this.a.K();
                return Unit.a;
            } finally {
                O0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class M implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ long D;

        public M(List list, long j) {
            this.C = list;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE friends SET created_at = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = O0.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            O0.this.a.g();
            try {
                lVarJ.X();
                O0.this.a.K();
                return Unit.a;
            } finally {
                O0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class N implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ long D;

        public N(List list, long j) {
            this.C = list;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE friends SET new_badge_seen_at = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = O0.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            O0.this.a.g();
            try {
                lVarJ.X();
                O0.this.a.K();
                return Unit.a;
            } finally {
                O0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class O implements Callable<Unit> {
        public final /* synthetic */ List C;

        public O(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE friends SET type = -4, favorite = 0, hidden = 0, brand_new = 0, phonetic_name = null, phone_number = '', nick_name = null, raw_phone_number = null, new_badge_seen_at = 0, new_badge_updated_at = 0, status_action_token = 0 WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = O0.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            O0.this.a.g();
            try {
                lVarJ.X();
                O0.this.a.K();
                return Unit.a;
            } finally {
                O0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class P extends s5.B {
        public P(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET contact_name = ?, phonetic_name = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class Q extends s5.B {
        public Q(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET ext = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class R extends s5.B {
        public R(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET favorite = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class S extends s5.B {
        public S(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET nick_name = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class T extends s5.B {
        public T(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET full_profile_image_url = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1604a extends s5.B {
        public C1604a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET hidden = ?, favorite = 0 WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1605b extends s5.B {
        public C1605b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET original_profile_image_url = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1606c extends s5.B {
        public C1606c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET profile_image_url = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1607d extends s5.B {
        public C1607d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET purged = ?, hidden = 0, nick_name = '' WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1608e extends s5.B {
        public C1608e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET suspected_impostor = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1609f extends s5.B {
        public C1609f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE friends \n            SET status_message = ?,\n                profile_image_url = ?,\n                full_profile_image_url = ?,\n                original_profile_image_url = ?,\n                uuid = ?,\n                name = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.O0$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1610g extends s5.B {
        public C1610g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE friends\n            SET\n                account_id = ?,\n                user_type = ?,\n                type = ?,\n                suspended = ?,\n                nick_name = ?,\n                access_permit = ?,\n                suspected_impostor = ?,\n                involved_chat_ids = ?,\n                chat_id = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.O0$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1611h extends s5.B {
        public C1611h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE friends\n            SET\n                account_id = ?,\n                user_type = ?,\n                type = ?,\n                suspended = ?,\n                v = ?,\n                name = ?,\n                status_message = ?,\n                status_action_token = ?,\n                profile_image_url = ?,\n                full_profile_image_url = ?,\n                original_profile_image_url = ?,\n                phone_number = ?,\n                chat_id = ?,\n                uuid = ?,\n                nick_name = ?,\n                favorite = ?,\n                hidden = ?,\n                suspected_impostor = ?,\n                purged = ?,\n                enc = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.O0$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1612i extends s5.B {
        public C1612i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE friends \n            SET name = ? \n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.O0$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1613j extends s5.B {
        public C1613j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE friends \n            SET profile_image_url = ? \n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.O0$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1614k extends s5.j<cs.p> {
        public C1614k(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `friends` (`_id`,`contact_id`,`id`,`type`,`uuid`,`phone_number`,`raw_phone_number`,`name`,`phonetic_name`,`profile_image_url`,`full_profile_image_url`,`original_profile_image_url`,`status_message`,`chat_id`,`brand_new`,`blocked`,`favorite`,`position`,`v`,`board_v`,`ext`,`nick_name`,`user_type`,`story_user_id`,`account_id`,`linked_services`,`hidden`,`purged`,`suspended`,`member_type`,`involved_chat_ids`,`contact_name`,`enc`,`created_at`,`new_badge_updated_at`,`new_badge_seen_at`,`status_action_token`,`access_permit`,`suspected_impostor`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.p pVar) {
            if (pVar.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, pVar.getPrimaryKey().longValue());
            }
            if (pVar.getContactId() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, pVar.getContactId().longValue());
            }
            if (pVar.getUserId() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, pVar.getUserId().longValue());
            }
            lVar.i1(4, pVar.getRelation());
            if (pVar.getUuid() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, pVar.getUuid());
            }
            lVar.S0(6, pVar.getPhoneNumber());
            if (pVar.getRawPhoneNumber() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, pVar.getRawPhoneNumber());
            }
            lVar.S0(8, pVar.getName());
            if (pVar.getPhoneticName() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, pVar.getPhoneticName());
            }
            if (pVar.getProfileImageUrl() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, pVar.getProfileImageUrl());
            }
            if (pVar.getFullProfileImageUrl() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, pVar.getFullProfileImageUrl());
            }
            if (pVar.getOriginalProfileImageUrl() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, pVar.getOriginalProfileImageUrl());
            }
            if (pVar.getStatusMessage() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, pVar.getStatusMessage());
            }
            lVar.i1(14, pVar.getChatId());
            lVar.i1(15, pVar.getBrandNew() ? 1L : 0L);
            lVar.i1(16, pVar.getBlocked() ? 1L : 0L);
            lVar.i1(17, pVar.getFavorite() ? 1L : 0L);
            lVar.i1(18, pVar.getPosition());
            if (pVar.getV() == null) {
                lVar.N1(19);
            } else {
                lVar.S0(19, pVar.getV());
            }
            if (pVar.getBoardV() == null) {
                lVar.N1(20);
            } else {
                lVar.S0(20, pVar.getBoardV());
            }
            if (pVar.getExt() == null) {
                lVar.N1(21);
            } else {
                lVar.S0(21, pVar.getExt());
            }
            if (pVar.getNickname() == null) {
                lVar.N1(22);
            } else {
                lVar.S0(22, pVar.getNickname());
            }
            lVar.i1(23, pVar.getUserType());
            if (pVar.getStoryUserId() == null) {
                lVar.N1(24);
            } else {
                lVar.i1(24, pVar.getStoryUserId().longValue());
            }
            if (pVar.getAccountId() == null) {
                lVar.N1(25);
            } else {
                lVar.i1(25, pVar.getAccountId().longValue());
            }
            if (pVar.getLinkedServices() == null) {
                lVar.N1(26);
            } else {
                lVar.S0(26, pVar.getLinkedServices());
            }
            lVar.i1(27, pVar.getHidden() ? 1L : 0L);
            lVar.i1(28, pVar.getPurged() ? 1L : 0L);
            lVar.i1(29, pVar.getSuspended() ? 1L : 0L);
            lVar.i1(30, pVar.getMemberType());
            if (pVar.getInvolvedChatIds() == null) {
                lVar.N1(31);
            } else {
                lVar.S0(31, pVar.getInvolvedChatIds());
            }
            if (pVar.getContactName() == null) {
                lVar.N1(32);
            } else {
                lVar.S0(32, pVar.getContactName());
            }
            if (pVar.getEncryptType() == null) {
                lVar.N1(33);
            } else {
                lVar.i1(33, pVar.getEncryptType().intValue());
            }
            if (pVar.getCreatedAt() == null) {
                lVar.N1(34);
            } else {
                lVar.i1(34, pVar.getCreatedAt().longValue());
            }
            if (pVar.getNewBadgeUpdatedAt() == null) {
                lVar.N1(35);
            } else {
                lVar.i1(35, pVar.getNewBadgeUpdatedAt().longValue());
            }
            if (pVar.getNewBadgeSeenAt() == null) {
                lVar.N1(36);
            } else {
                lVar.i1(36, pVar.getNewBadgeSeenAt().longValue());
            }
            if (pVar.getStatusActionToken() == null) {
                lVar.N1(37);
            } else {
                lVar.i1(37, pVar.getStatusActionToken().longValue());
            }
            if (pVar.getAccessPermit() == null) {
                lVar.N1(38);
            } else {
                lVar.S0(38, pVar.getAccessPermit());
            }
            lVar.i1(39, pVar.getSuspectedImpostor() ? 1L : 0L);
        }
    }

    /* JADX INFO: renamed from: as.O0$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1615l extends s5.B {
        public C1615l(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET involved_chat_ids = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1616m extends s5.B {
        public C1616m(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET chat_id = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1617n extends s5.B {
        public C1617n(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE friends SET v = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: as.O0$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class CallableC1618o implements Callable<Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ long D;

        public CallableC1618o(boolean z, long j) {
            this.C = z;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.h.b();
            lVarB.i1(1, this.C ? 1L : 0L);
            lVarB.i1(2, this.D);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.h.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.O0$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class CallableC1619p implements Callable<Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ long D;

        public CallableC1619p(boolean z, long j) {
            this.C = z;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.k.b();
            lVarB.i1(1, this.C ? 1L : 0L);
            lVarB.i1(2, this.D);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.k.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.O0$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class C1620q extends s5.i<cs.p> {
        public C1620q(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `friends` SET `_id` = ?,`contact_id` = ?,`id` = ?,`type` = ?,`uuid` = ?,`phone_number` = ?,`raw_phone_number` = ?,`name` = ?,`phonetic_name` = ?,`profile_image_url` = ?,`full_profile_image_url` = ?,`original_profile_image_url` = ?,`status_message` = ?,`chat_id` = ?,`brand_new` = ?,`blocked` = ?,`favorite` = ?,`position` = ?,`v` = ?,`board_v` = ?,`ext` = ?,`nick_name` = ?,`user_type` = ?,`story_user_id` = ?,`account_id` = ?,`linked_services` = ?,`hidden` = ?,`purged` = ?,`suspended` = ?,`member_type` = ?,`involved_chat_ids` = ?,`contact_name` = ?,`enc` = ?,`created_at` = ?,`new_badge_updated_at` = ?,`new_badge_seen_at` = ?,`status_action_token` = ?,`access_permit` = ?,`suspected_impostor` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.p pVar) {
            if (pVar.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, pVar.getPrimaryKey().longValue());
            }
            if (pVar.getContactId() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, pVar.getContactId().longValue());
            }
            if (pVar.getUserId() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, pVar.getUserId().longValue());
            }
            lVar.i1(4, pVar.getRelation());
            if (pVar.getUuid() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, pVar.getUuid());
            }
            lVar.S0(6, pVar.getPhoneNumber());
            if (pVar.getRawPhoneNumber() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, pVar.getRawPhoneNumber());
            }
            lVar.S0(8, pVar.getName());
            if (pVar.getPhoneticName() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, pVar.getPhoneticName());
            }
            if (pVar.getProfileImageUrl() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, pVar.getProfileImageUrl());
            }
            if (pVar.getFullProfileImageUrl() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, pVar.getFullProfileImageUrl());
            }
            if (pVar.getOriginalProfileImageUrl() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, pVar.getOriginalProfileImageUrl());
            }
            if (pVar.getStatusMessage() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, pVar.getStatusMessage());
            }
            lVar.i1(14, pVar.getChatId());
            lVar.i1(15, pVar.getBrandNew() ? 1L : 0L);
            lVar.i1(16, pVar.getBlocked() ? 1L : 0L);
            lVar.i1(17, pVar.getFavorite() ? 1L : 0L);
            lVar.i1(18, pVar.getPosition());
            if (pVar.getV() == null) {
                lVar.N1(19);
            } else {
                lVar.S0(19, pVar.getV());
            }
            if (pVar.getBoardV() == null) {
                lVar.N1(20);
            } else {
                lVar.S0(20, pVar.getBoardV());
            }
            if (pVar.getExt() == null) {
                lVar.N1(21);
            } else {
                lVar.S0(21, pVar.getExt());
            }
            if (pVar.getNickname() == null) {
                lVar.N1(22);
            } else {
                lVar.S0(22, pVar.getNickname());
            }
            lVar.i1(23, pVar.getUserType());
            if (pVar.getStoryUserId() == null) {
                lVar.N1(24);
            } else {
                lVar.i1(24, pVar.getStoryUserId().longValue());
            }
            if (pVar.getAccountId() == null) {
                lVar.N1(25);
            } else {
                lVar.i1(25, pVar.getAccountId().longValue());
            }
            if (pVar.getLinkedServices() == null) {
                lVar.N1(26);
            } else {
                lVar.S0(26, pVar.getLinkedServices());
            }
            lVar.i1(27, pVar.getHidden() ? 1L : 0L);
            lVar.i1(28, pVar.getPurged() ? 1L : 0L);
            lVar.i1(29, pVar.getSuspended() ? 1L : 0L);
            lVar.i1(30, pVar.getMemberType());
            if (pVar.getInvolvedChatIds() == null) {
                lVar.N1(31);
            } else {
                lVar.S0(31, pVar.getInvolvedChatIds());
            }
            if (pVar.getContactName() == null) {
                lVar.N1(32);
            } else {
                lVar.S0(32, pVar.getContactName());
            }
            if (pVar.getEncryptType() == null) {
                lVar.N1(33);
            } else {
                lVar.i1(33, pVar.getEncryptType().intValue());
            }
            if (pVar.getCreatedAt() == null) {
                lVar.N1(34);
            } else {
                lVar.i1(34, pVar.getCreatedAt().longValue());
            }
            if (pVar.getNewBadgeUpdatedAt() == null) {
                lVar.N1(35);
            } else {
                lVar.i1(35, pVar.getNewBadgeUpdatedAt().longValue());
            }
            if (pVar.getNewBadgeSeenAt() == null) {
                lVar.N1(36);
            } else {
                lVar.i1(36, pVar.getNewBadgeSeenAt().longValue());
            }
            if (pVar.getStatusActionToken() == null) {
                lVar.N1(37);
            } else {
                lVar.i1(37, pVar.getStatusActionToken().longValue());
            }
            if (pVar.getAccessPermit() == null) {
                lVar.N1(38);
            } else {
                lVar.S0(38, pVar.getAccessPermit());
            }
            lVar.i1(39, pVar.getSuspectedImpostor() ? 1L : 0L);
            if (pVar.getPrimaryKey() == null) {
                lVar.N1(40);
            } else {
                lVar.i1(40, pVar.getPrimaryKey().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.O0$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class CallableC1621r implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ int D;
        public final /* synthetic */ int E;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ String G;
        public final /* synthetic */ String H;
        public final /* synthetic */ boolean I;
        public final /* synthetic */ String J;
        public final /* synthetic */ long K;
        public final /* synthetic */ long L;

        public CallableC1621r(long j, int i, int i2, boolean z, String str, String str2, boolean z2, String str3, long j2, long j3) {
            this.C = j;
            this.D = i;
            this.E = i2;
            this.F = z;
            this.G = str;
            this.H = str2;
            this.I = z2;
            this.J = str3;
            this.K = j2;
            this.L = j3;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.q.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            lVarB.i1(3, this.E);
            lVarB.i1(4, this.F ? 1L : 0L);
            lVarB.S0(5, this.G);
            String str = this.H;
            if (str == null) {
                lVarB.N1(6);
            } else {
                lVarB.S0(6, str);
            }
            lVarB.i1(7, this.I ? 1L : 0L);
            String str2 = this.J;
            if (str2 == null) {
                lVarB.N1(8);
            } else {
                lVarB.S0(8, str2);
            }
            lVarB.i1(9, this.K);
            lVarB.i1(10, this.L);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.q.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.O0$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class CallableC1622s implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ int D;
        public final /* synthetic */ int E;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ String G;
        public final /* synthetic */ String H;
        public final /* synthetic */ String I;
        public final /* synthetic */ long J;
        public final /* synthetic */ String K;
        public final /* synthetic */ String L;
        public final /* synthetic */ String M;
        public final /* synthetic */ String N;
        public final /* synthetic */ Long O;
        public final /* synthetic */ String P;
        public final /* synthetic */ String Q;
        public final /* synthetic */ boolean R;
        public final /* synthetic */ boolean S;
        public final /* synthetic */ boolean T;
        public final /* synthetic */ boolean U;
        public final /* synthetic */ int V;
        public final /* synthetic */ long W;

        public CallableC1622s(long j, int i, int i2, boolean z, String str, String str2, String str3, long j2, String str4, String str5, String str6, String str7, Long l, String str8, String str9, boolean z2, boolean z3, boolean z4, boolean z5, int i3, long j3) {
            this.C = j;
            this.D = i;
            this.E = i2;
            this.F = z;
            this.G = str;
            this.H = str2;
            this.I = str3;
            this.J = j2;
            this.K = str4;
            this.L = str5;
            this.M = str6;
            this.N = str7;
            this.O = l;
            this.P = str8;
            this.Q = str9;
            this.R = z2;
            this.S = z3;
            this.T = z4;
            this.U = z5;
            this.V = i3;
            this.W = j3;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.r.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            lVarB.i1(3, this.E);
            lVarB.i1(4, this.F ? 1L : 0L);
            String str = this.G;
            if (str == null) {
                lVarB.N1(5);
            } else {
                lVarB.S0(5, str);
            }
            lVarB.S0(6, this.H);
            String str2 = this.I;
            if (str2 == null) {
                lVarB.N1(7);
            } else {
                lVarB.S0(7, str2);
            }
            lVarB.i1(8, this.J);
            String str3 = this.K;
            if (str3 == null) {
                lVarB.N1(9);
            } else {
                lVarB.S0(9, str3);
            }
            String str4 = this.L;
            if (str4 == null) {
                lVarB.N1(10);
            } else {
                lVarB.S0(10, str4);
            }
            String str5 = this.M;
            if (str5 == null) {
                lVarB.N1(11);
            } else {
                lVarB.S0(11, str5);
            }
            String str6 = this.N;
            if (str6 == null) {
                lVarB.N1(12);
            } else {
                lVarB.S0(12, str6);
            }
            Long l = this.O;
            if (l == null) {
                lVarB.N1(13);
            } else {
                lVarB.i1(13, l.longValue());
            }
            String str7 = this.P;
            if (str7 == null) {
                lVarB.N1(14);
            } else {
                lVarB.S0(14, str7);
            }
            String str8 = this.Q;
            if (str8 == null) {
                lVarB.N1(15);
            } else {
                lVarB.S0(15, str8);
            }
            lVarB.i1(16, this.R ? 1L : 0L);
            lVarB.i1(17, this.S ? 1L : 0L);
            lVarB.i1(18, this.T ? 1L : 0L);
            lVarB.i1(19, this.U ? 1L : 0L);
            lVarB.i1(20, this.V);
            lVarB.i1(21, this.W);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.r.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.O0$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class CallableC1623t implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public CallableC1623t(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.s.b();
            lVarB.S0(1, this.C);
            lVarB.i1(2, this.D);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.s.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class u implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public u(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.t.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.t.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class v implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public v(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.u.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.u.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class w implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ long D;

        public w(long j, long j2) {
            this.C = j;
            this.D = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.v.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.v.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class x implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public x(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = O0.this.w.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                O0.this.a.g();
                try {
                    lVarB.X();
                    O0.this.a.K();
                    return Unit.a;
                } finally {
                    O0.this.a.m();
                }
            } finally {
                O0.this.w.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class y implements Callable<List<EncryptedTalkChannel>> {
        public final /* synthetic */ s5.v C;

        public y(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<EncryptedTalkChannel> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "type");
                int iD3 = w5.a.d(cursorC, "uuid");
                int iD4 = w5.a.d(cursorC, "name");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "chat_id");
                int iD10 = w5.a.d(cursorC, "brand_new");
                int iD11 = w5.a.d(cursorC, "favorite");
                int iD12 = w5.a.d(cursorC, "v");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "user_type");
                int iD15 = w5.a.d(cursorC, "account_id");
                int iD16 = w5.a.d(cursorC, "hidden");
                int iD17 = w5.a.d(cursorC, "purged");
                int iD18 = w5.a.d(cursorC, "suspended");
                int iD19 = w5.a.d(cursorC, "involved_chat_ids");
                int iD20 = w5.a.d(cursorC, "enc");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    int i2 = cursorC.getInt(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string4 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string5 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string6 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    long j = cursorC.getLong(iD9);
                    boolean z = cursorC.getInt(iD10) != 0;
                    boolean z2 = cursorC.getInt(iD11) != 0;
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i3 = i;
                    int i4 = cursorC.getInt(i3);
                    int i5 = iD;
                    int i6 = iD15;
                    Long lValueOf2 = cursorC.isNull(i6) ? null : Long.valueOf(cursorC.getLong(i6));
                    iD15 = i6;
                    int i7 = iD16;
                    boolean z3 = cursorC.getInt(i7) != 0;
                    iD16 = i7;
                    int i8 = iD17;
                    boolean z4 = cursorC.getInt(i8) != 0;
                    iD17 = i8;
                    int i9 = iD18;
                    boolean z5 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    String string9 = cursorC.isNull(i10) ? null : cursorC.getString(i10);
                    iD19 = i10;
                    int i11 = iD20;
                    iD20 = i11;
                    arrayList.add(new EncryptedTalkChannel(lValueOf2, z, j, cursorC.getInt(i11), string8, z2, string4, z3, string9, string2, string5, string3, z4, i2, string6, z5, lValueOf, i4, string, string7));
                    iD = i5;
                    i = i3;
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

    /* JADX INFO: compiled from: TalkChannelDao_Impl.java */
    public class z implements Callable<List<EncryptedTalkChannel>> {
        public final /* synthetic */ s5.v C;

        public z(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<EncryptedTalkChannel> call() throws Exception {
            Cursor cursorC = w5.b.c(O0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "type");
                int iD3 = w5.a.d(cursorC, "uuid");
                int iD4 = w5.a.d(cursorC, "name");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "chat_id");
                int iD10 = w5.a.d(cursorC, "brand_new");
                int iD11 = w5.a.d(cursorC, "favorite");
                int iD12 = w5.a.d(cursorC, "v");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "user_type");
                int iD15 = w5.a.d(cursorC, "account_id");
                int iD16 = w5.a.d(cursorC, "hidden");
                int iD17 = w5.a.d(cursorC, "purged");
                int iD18 = w5.a.d(cursorC, "suspended");
                int iD19 = w5.a.d(cursorC, "involved_chat_ids");
                int iD20 = w5.a.d(cursorC, "enc");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    int i2 = cursorC.getInt(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string4 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string5 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string6 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    long j = cursorC.getLong(iD9);
                    boolean z = cursorC.getInt(iD10) != 0;
                    boolean z2 = cursorC.getInt(iD11) != 0;
                    String string7 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i3 = i;
                    int i4 = cursorC.getInt(i3);
                    int i5 = iD;
                    int i6 = iD15;
                    Long lValueOf2 = cursorC.isNull(i6) ? null : Long.valueOf(cursorC.getLong(i6));
                    iD15 = i6;
                    int i7 = iD16;
                    boolean z3 = cursorC.getInt(i7) != 0;
                    iD16 = i7;
                    int i8 = iD17;
                    boolean z4 = cursorC.getInt(i8) != 0;
                    iD17 = i8;
                    int i9 = iD18;
                    boolean z5 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    String string9 = cursorC.isNull(i10) ? null : cursorC.getString(i10);
                    iD19 = i10;
                    int i11 = iD20;
                    iD20 = i11;
                    arrayList.add(new EncryptedTalkChannel(lValueOf2, z, j, cursorC.getInt(i11), string8, z2, string4, z3, string9, string2, string5, string3, z4, i2, string6, z5, lValueOf, i4, string, string7));
                    iD = i5;
                    i = i3;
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

    public O0(s5.s sVar) {
        this.a = sVar;
        this.b = new C1614k(sVar);
        this.c = new C1620q(sVar);
        this.d = new B(sVar);
        this.e = new J(sVar);
        this.f = new P(sVar);
        this.g = new Q(sVar);
        this.h = new R(sVar);
        this.i = new S(sVar);
        this.j = new T(sVar);
        this.k = new C1604a(sVar);
        this.l = new C1605b(sVar);
        this.m = new C1606c(sVar);
        this.n = new C1607d(sVar);
        this.o = new C1608e(sVar);
        this.p = new C1609f(sVar);
        this.q = new C1610g(sVar);
        this.r = new C1611h(sVar);
        this.s = new C1612i(sVar);
        this.t = new C1613j(sVar);
        this.u = new C1615l(sVar);
        this.v = new C1616m(sVar);
        this.w = new C1617n(sVar);
    }

    public static List<Class<?>> N0() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.E0
    public cs.p A(long j) throws Throwable {
        s5.v vVar;
        cs.p pVar;
        s5.v vVarE = s5.v.e("SELECT * FROM friends WHERE id = ? AND type in (1,2,3)", 1);
        vVarE.i1(1, j);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "contact_id");
            int iD3 = w5.a.d(cursorC, "id");
            int iD4 = w5.a.d(cursorC, "type");
            int iD5 = w5.a.d(cursorC, "uuid");
            int iD6 = w5.a.d(cursorC, "phone_number");
            int iD7 = w5.a.d(cursorC, "raw_phone_number");
            int iD8 = w5.a.d(cursorC, "name");
            int iD9 = w5.a.d(cursorC, "phonetic_name");
            int iD10 = w5.a.d(cursorC, "profile_image_url");
            int iD11 = w5.a.d(cursorC, "full_profile_image_url");
            int iD12 = w5.a.d(cursorC, "original_profile_image_url");
            int iD13 = w5.a.d(cursorC, "status_message");
            int iD14 = w5.a.d(cursorC, "chat_id");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "brand_new");
                int iD16 = w5.a.d(cursorC, "blocked");
                int iD17 = w5.a.d(cursorC, "favorite");
                int iD18 = w5.a.d(cursorC, "position");
                int iD19 = w5.a.d(cursorC, "v");
                int iD20 = w5.a.d(cursorC, "board_v");
                int iD21 = w5.a.d(cursorC, "ext");
                int iD22 = w5.a.d(cursorC, "nick_name");
                int iD23 = w5.a.d(cursorC, "user_type");
                int iD24 = w5.a.d(cursorC, "story_user_id");
                int iD25 = w5.a.d(cursorC, "account_id");
                int iD26 = w5.a.d(cursorC, "linked_services");
                int iD27 = w5.a.d(cursorC, "hidden");
                int iD28 = w5.a.d(cursorC, "purged");
                int iD29 = w5.a.d(cursorC, "suspended");
                int iD30 = w5.a.d(cursorC, "member_type");
                int iD31 = w5.a.d(cursorC, "involved_chat_ids");
                int iD32 = w5.a.d(cursorC, "contact_name");
                int iD33 = w5.a.d(cursorC, "enc");
                int iD34 = w5.a.d(cursorC, "created_at");
                int iD35 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD36 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD37 = w5.a.d(cursorC, "status_action_token");
                int iD38 = w5.a.d(cursorC, "access_permit");
                int iD39 = w5.a.d(cursorC, "suspected_impostor");
                if (cursorC.moveToFirst()) {
                    pVar = new cs.p(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2)), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.isNull(iD12) ? null : cursorC.getString(iD12), cursorC.isNull(iD13) ? null : cursorC.getString(iD13), cursorC.getLong(iD14), cursorC.getInt(iD15) != 0, cursorC.getInt(iD16) != 0, cursorC.getInt(iD17) != 0, cursorC.getInt(iD18), cursorC.isNull(iD19) ? null : cursorC.getString(iD19), cursorC.isNull(iD20) ? null : cursorC.getString(iD20), cursorC.isNull(iD21) ? null : cursorC.getString(iD21), cursorC.isNull(iD22) ? null : cursorC.getString(iD22), cursorC.getInt(iD23), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : Long.valueOf(cursorC.getLong(iD25)), cursorC.isNull(iD26) ? null : cursorC.getString(iD26), cursorC.getInt(iD27) != 0, cursorC.getInt(iD28) != 0, cursorC.getInt(iD29) != 0, cursorC.getInt(iD30), cursorC.isNull(iD31) ? null : cursorC.getString(iD31), cursorC.isNull(iD32) ? null : cursorC.getString(iD32), cursorC.isNull(iD33) ? null : Integer.valueOf(cursorC.getInt(iD33)), cursorC.isNull(iD34) ? null : Long.valueOf(cursorC.getLong(iD34)), cursorC.isNull(iD35) ? null : Long.valueOf(cursorC.getLong(iD35)), cursorC.isNull(iD36) ? null : Long.valueOf(cursorC.getLong(iD36)), cursorC.isNull(iD37) ? null : Long.valueOf(cursorC.getLong(iD37)), cursorC.isNull(iD38) ? null : cursorC.getString(iD38), cursorC.getInt(iD39) != 0);
                } else {
                    pVar = null;
                }
                cursorC.close();
                vVar.k();
                return pVar;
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

    @Override // as.E0
    public List<cs.p> B(List<Long> list) throws Throwable {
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
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM friends WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND type in (1,2,3)");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "contact_id");
            iD3 = w5.a.d(cursorC, "id");
            iD4 = w5.a.d(cursorC, "type");
            iD5 = w5.a.d(cursorC, "uuid");
            iD6 = w5.a.d(cursorC, "phone_number");
            iD7 = w5.a.d(cursorC, "raw_phone_number");
            iD8 = w5.a.d(cursorC, "name");
            iD9 = w5.a.d(cursorC, "phonetic_name");
            iD10 = w5.a.d(cursorC, "profile_image_url");
            iD11 = w5.a.d(cursorC, "full_profile_image_url");
            iD12 = w5.a.d(cursorC, "original_profile_image_url");
            iD13 = w5.a.d(cursorC, "status_message");
            iD14 = w5.a.d(cursorC, "chat_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "brand_new");
            int iD16 = w5.a.d(cursorC, "blocked");
            int iD17 = w5.a.d(cursorC, "favorite");
            int iD18 = w5.a.d(cursorC, "position");
            int iD19 = w5.a.d(cursorC, "v");
            int iD20 = w5.a.d(cursorC, "board_v");
            int iD21 = w5.a.d(cursorC, "ext");
            int iD22 = w5.a.d(cursorC, "nick_name");
            int iD23 = w5.a.d(cursorC, "user_type");
            int iD24 = w5.a.d(cursorC, "story_user_id");
            int iD25 = w5.a.d(cursorC, "account_id");
            int iD26 = w5.a.d(cursorC, "linked_services");
            int iD27 = w5.a.d(cursorC, "hidden");
            int iD28 = w5.a.d(cursorC, "purged");
            int iD29 = w5.a.d(cursorC, "suspended");
            int iD30 = w5.a.d(cursorC, "member_type");
            int iD31 = w5.a.d(cursorC, "involved_chat_ids");
            int iD32 = w5.a.d(cursorC, "contact_name");
            int iD33 = w5.a.d(cursorC, "enc");
            int iD34 = w5.a.d(cursorC, "created_at");
            int iD35 = w5.a.d(cursorC, "new_badge_updated_at");
            int iD36 = w5.a.d(cursorC, "new_badge_seen_at");
            int iD37 = w5.a.d(cursorC, "status_action_token");
            int iD38 = w5.a.d(cursorC, "access_permit");
            int iD39 = w5.a.d(cursorC, "suspected_impostor");
            int i2 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                Long lValueOf2 = cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2));
                Long lValueOf3 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                int i3 = cursorC.getInt(iD4);
                String string = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                String string2 = cursorC.getString(iD6);
                String string3 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                String string4 = cursorC.getString(iD8);
                String string5 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                String string6 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                String string9 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                int i4 = i2;
                long j = cursorC.getLong(i4);
                int i5 = iD;
                int i6 = iD15;
                boolean z2 = cursorC.getInt(i6) != 0;
                iD15 = i6;
                int i7 = iD16;
                boolean z3 = cursorC.getInt(i7) != 0;
                iD16 = i7;
                int i8 = iD17;
                boolean z4 = cursorC.getInt(i8) != 0;
                iD17 = i8;
                int i9 = iD18;
                int i10 = cursorC.getInt(i9);
                iD18 = i9;
                int i11 = iD19;
                String string10 = cursorC.isNull(i11) ? null : cursorC.getString(i11);
                iD19 = i11;
                int i12 = iD20;
                String string11 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                iD20 = i12;
                int i13 = iD21;
                String string12 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                iD21 = i13;
                int i14 = iD22;
                String string13 = cursorC.isNull(i14) ? null : cursorC.getString(i14);
                iD22 = i14;
                int i15 = iD23;
                int i16 = cursorC.getInt(i15);
                iD23 = i15;
                int i17 = iD24;
                Long lValueOf4 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                iD24 = i17;
                int i18 = iD25;
                Long lValueOf5 = cursorC.isNull(i18) ? null : Long.valueOf(cursorC.getLong(i18));
                iD25 = i18;
                int i19 = iD26;
                String string14 = cursorC.isNull(i19) ? null : cursorC.getString(i19);
                iD26 = i19;
                int i20 = iD27;
                boolean z5 = cursorC.getInt(i20) != 0;
                iD27 = i20;
                int i21 = iD28;
                boolean z6 = cursorC.getInt(i21) != 0;
                iD28 = i21;
                int i22 = iD29;
                boolean z7 = cursorC.getInt(i22) != 0;
                iD29 = i22;
                int i23 = iD30;
                int i24 = cursorC.getInt(i23);
                iD30 = i23;
                int i25 = iD31;
                String string15 = cursorC.isNull(i25) ? null : cursorC.getString(i25);
                iD31 = i25;
                int i26 = iD32;
                String string16 = cursorC.isNull(i26) ? null : cursorC.getString(i26);
                iD32 = i26;
                int i27 = iD33;
                Integer numValueOf = cursorC.isNull(i27) ? null : Integer.valueOf(cursorC.getInt(i27));
                iD33 = i27;
                int i28 = iD34;
                Long lValueOf6 = cursorC.isNull(i28) ? null : Long.valueOf(cursorC.getLong(i28));
                iD34 = i28;
                int i29 = iD35;
                Long lValueOf7 = cursorC.isNull(i29) ? null : Long.valueOf(cursorC.getLong(i29));
                iD35 = i29;
                int i30 = iD36;
                Long lValueOf8 = cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30));
                iD36 = i30;
                int i31 = iD37;
                Long lValueOf9 = cursorC.isNull(i31) ? null : Long.valueOf(cursorC.getLong(i31));
                iD37 = i31;
                int i32 = iD38;
                String string17 = cursorC.isNull(i32) ? null : cursorC.getString(i32);
                iD38 = i32;
                int i33 = iD39;
                iD39 = i33;
                arrayList.add(new cs.p(lValueOf, lValueOf2, lValueOf3, i3, string, string2, string3, string4, string5, string6, string7, string8, string9, j, z2, z3, z4, i10, string10, string11, string12, string13, i16, lValueOf4, lValueOf5, string14, z5, z6, z7, i24, string15, string16, numValueOf, lValueOf6, lValueOf7, lValueOf8, lValueOf9, string17, cursorC.getInt(i33) != 0));
                iD = i5;
                i2 = i4;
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

    @Override // as.E0
    public Object C(Continuation<? super List<cs.p>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM friends WHERE type in (1,2,3)", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new F(vVarE), continuation);
    }

    @Override // as.E0
    public Object D(Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT id FROM friends \n        WHERE user_type IN (1, 2) AND type NOT IN (1, 2, 3)\n        AND (involved_chat_ids IS NULL OR involved_chat_ids = '' OR involved_chat_ids = '[]')\n    ", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new G(vVarE), continuation);
    }

    @Override // as.E0
    public List<cs.p> E() throws Throwable {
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
        s5.v vVarE = s5.v.e("SELECT * FROM friends WHERE type not in (1,2,3)", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "contact_id");
            iD3 = w5.a.d(cursorC, "id");
            iD4 = w5.a.d(cursorC, "type");
            iD5 = w5.a.d(cursorC, "uuid");
            iD6 = w5.a.d(cursorC, "phone_number");
            iD7 = w5.a.d(cursorC, "raw_phone_number");
            iD8 = w5.a.d(cursorC, "name");
            iD9 = w5.a.d(cursorC, "phonetic_name");
            iD10 = w5.a.d(cursorC, "profile_image_url");
            iD11 = w5.a.d(cursorC, "full_profile_image_url");
            iD12 = w5.a.d(cursorC, "original_profile_image_url");
            iD13 = w5.a.d(cursorC, "status_message");
            iD14 = w5.a.d(cursorC, "chat_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "brand_new");
            int iD16 = w5.a.d(cursorC, "blocked");
            int iD17 = w5.a.d(cursorC, "favorite");
            int iD18 = w5.a.d(cursorC, "position");
            int iD19 = w5.a.d(cursorC, "v");
            int iD20 = w5.a.d(cursorC, "board_v");
            int iD21 = w5.a.d(cursorC, "ext");
            int iD22 = w5.a.d(cursorC, "nick_name");
            int iD23 = w5.a.d(cursorC, "user_type");
            int iD24 = w5.a.d(cursorC, "story_user_id");
            int iD25 = w5.a.d(cursorC, "account_id");
            int iD26 = w5.a.d(cursorC, "linked_services");
            int iD27 = w5.a.d(cursorC, "hidden");
            int iD28 = w5.a.d(cursorC, "purged");
            int iD29 = w5.a.d(cursorC, "suspended");
            int iD30 = w5.a.d(cursorC, "member_type");
            int iD31 = w5.a.d(cursorC, "involved_chat_ids");
            int iD32 = w5.a.d(cursorC, "contact_name");
            int iD33 = w5.a.d(cursorC, "enc");
            int iD34 = w5.a.d(cursorC, "created_at");
            int iD35 = w5.a.d(cursorC, "new_badge_updated_at");
            int iD36 = w5.a.d(cursorC, "new_badge_seen_at");
            int iD37 = w5.a.d(cursorC, "status_action_token");
            int iD38 = w5.a.d(cursorC, "access_permit");
            int iD39 = w5.a.d(cursorC, "suspected_impostor");
            int i = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                Long lValueOf2 = cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2));
                Long lValueOf3 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                int i2 = cursorC.getInt(iD4);
                String string = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                String string2 = cursorC.getString(iD6);
                String string3 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                String string4 = cursorC.getString(iD8);
                String string5 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                String string6 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                String string9 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                int i3 = i;
                long j = cursorC.getLong(i3);
                int i4 = iD;
                int i5 = iD15;
                boolean z2 = cursorC.getInt(i5) != 0;
                iD15 = i5;
                int i6 = iD16;
                boolean z3 = cursorC.getInt(i6) != 0;
                iD16 = i6;
                int i7 = iD17;
                boolean z4 = cursorC.getInt(i7) != 0;
                iD17 = i7;
                int i8 = iD18;
                int i9 = cursorC.getInt(i8);
                iD18 = i8;
                int i10 = iD19;
                String string10 = cursorC.isNull(i10) ? null : cursorC.getString(i10);
                iD19 = i10;
                int i11 = iD20;
                String string11 = cursorC.isNull(i11) ? null : cursorC.getString(i11);
                iD20 = i11;
                int i12 = iD21;
                String string12 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                iD21 = i12;
                int i13 = iD22;
                String string13 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                iD22 = i13;
                int i14 = iD23;
                int i15 = cursorC.getInt(i14);
                iD23 = i14;
                int i16 = iD24;
                Long lValueOf4 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                iD24 = i16;
                int i17 = iD25;
                Long lValueOf5 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                iD25 = i17;
                int i18 = iD26;
                String string14 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                iD26 = i18;
                int i19 = iD27;
                boolean z5 = cursorC.getInt(i19) != 0;
                iD27 = i19;
                int i20 = iD28;
                boolean z6 = cursorC.getInt(i20) != 0;
                iD28 = i20;
                int i21 = iD29;
                boolean z7 = cursorC.getInt(i21) != 0;
                iD29 = i21;
                int i22 = iD30;
                int i23 = cursorC.getInt(i22);
                iD30 = i22;
                int i24 = iD31;
                String string15 = cursorC.isNull(i24) ? null : cursorC.getString(i24);
                iD31 = i24;
                int i25 = iD32;
                String string16 = cursorC.isNull(i25) ? null : cursorC.getString(i25);
                iD32 = i25;
                int i26 = iD33;
                Integer numValueOf = cursorC.isNull(i26) ? null : Integer.valueOf(cursorC.getInt(i26));
                iD33 = i26;
                int i27 = iD34;
                Long lValueOf6 = cursorC.isNull(i27) ? null : Long.valueOf(cursorC.getLong(i27));
                iD34 = i27;
                int i28 = iD35;
                Long lValueOf7 = cursorC.isNull(i28) ? null : Long.valueOf(cursorC.getLong(i28));
                iD35 = i28;
                int i29 = iD36;
                Long lValueOf8 = cursorC.isNull(i29) ? null : Long.valueOf(cursorC.getLong(i29));
                iD36 = i29;
                int i30 = iD37;
                Long lValueOf9 = cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30));
                iD37 = i30;
                int i31 = iD38;
                String string17 = cursorC.isNull(i31) ? null : cursorC.getString(i31);
                iD38 = i31;
                int i32 = iD39;
                iD39 = i32;
                arrayList.add(new cs.p(lValueOf, lValueOf2, lValueOf3, i2, string, string2, string3, string4, string5, string6, string7, string8, string9, j, z2, z3, z4, i9, string10, string11, string12, string13, i15, lValueOf4, lValueOf5, string14, z5, z6, z7, i23, string15, string16, numValueOf, lValueOf6, lValueOf7, lValueOf8, lValueOf9, string17, cursorC.getInt(i32) != 0));
                iD = i4;
                i = i3;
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

    @Override // as.E0
    public Object F(long[] jArr, Continuation<? super List<EncryptedTalkChannel>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT ");
        sbB.append("\n");
        sbB.append("            id, ");
        sbB.append("\n");
        sbB.append("            name, ");
        sbB.append("\n");
        sbB.append("            profile_image_url, ");
        sbB.append("\n");
        sbB.append("            full_profile_image_url, ");
        sbB.append("\n");
        sbB.append("            original_profile_image_url,");
        sbB.append("\n");
        sbB.append("            status_message,");
        sbB.append("\n");
        sbB.append("            chat_id,");
        sbB.append("\n");
        sbB.append("            user_type,");
        sbB.append("\n");
        sbB.append("            type,");
        sbB.append("\n");
        sbB.append("            account_id,");
        sbB.append("\n");
        sbB.append("            uuid,");
        sbB.append("\n");
        sbB.append("            involved_chat_ids,");
        sbB.append("\n");
        sbB.append("            suspended,");
        sbB.append("\n");
        sbB.append("            hidden,");
        sbB.append("\n");
        sbB.append("            purged,");
        sbB.append("\n");
        sbB.append("            brand_new,");
        sbB.append("\n");
        sbB.append("            favorite,");
        sbB.append("\n");
        sbB.append("            v,");
        sbB.append("\n");
        sbB.append("            ext,");
        sbB.append("\n");
        sbB.append("            enc ");
        sbB.append("\n");
        sbB.append("        FROM friends ");
        sbB.append("\n");
        sbB.append("        WHERE user_type IN (1, 2) AND id IN (");
        int length = jArr.length;
        w5.e.a(sbB, length);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("    ");
        s5.v vVarE = s5.v.e(sbB.toString(), length);
        int i = 1;
        for (long j : jArr) {
            vVarE.i1(i, j);
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new H(vVarE), continuation);
    }

    @Override // as.E0
    public List<cs.p> G(List<Long> list) throws Throwable {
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
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM friends WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "contact_id");
            iD3 = w5.a.d(cursorC, "id");
            iD4 = w5.a.d(cursorC, "type");
            iD5 = w5.a.d(cursorC, "uuid");
            iD6 = w5.a.d(cursorC, "phone_number");
            iD7 = w5.a.d(cursorC, "raw_phone_number");
            iD8 = w5.a.d(cursorC, "name");
            iD9 = w5.a.d(cursorC, "phonetic_name");
            iD10 = w5.a.d(cursorC, "profile_image_url");
            iD11 = w5.a.d(cursorC, "full_profile_image_url");
            iD12 = w5.a.d(cursorC, "original_profile_image_url");
            iD13 = w5.a.d(cursorC, "status_message");
            iD14 = w5.a.d(cursorC, "chat_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "brand_new");
            int iD16 = w5.a.d(cursorC, "blocked");
            int iD17 = w5.a.d(cursorC, "favorite");
            int iD18 = w5.a.d(cursorC, "position");
            int iD19 = w5.a.d(cursorC, "v");
            int iD20 = w5.a.d(cursorC, "board_v");
            int iD21 = w5.a.d(cursorC, "ext");
            int iD22 = w5.a.d(cursorC, "nick_name");
            int iD23 = w5.a.d(cursorC, "user_type");
            int iD24 = w5.a.d(cursorC, "story_user_id");
            int iD25 = w5.a.d(cursorC, "account_id");
            int iD26 = w5.a.d(cursorC, "linked_services");
            int iD27 = w5.a.d(cursorC, "hidden");
            int iD28 = w5.a.d(cursorC, "purged");
            int iD29 = w5.a.d(cursorC, "suspended");
            int iD30 = w5.a.d(cursorC, "member_type");
            int iD31 = w5.a.d(cursorC, "involved_chat_ids");
            int iD32 = w5.a.d(cursorC, "contact_name");
            int iD33 = w5.a.d(cursorC, "enc");
            int iD34 = w5.a.d(cursorC, "created_at");
            int iD35 = w5.a.d(cursorC, "new_badge_updated_at");
            int iD36 = w5.a.d(cursorC, "new_badge_seen_at");
            int iD37 = w5.a.d(cursorC, "status_action_token");
            int iD38 = w5.a.d(cursorC, "access_permit");
            int iD39 = w5.a.d(cursorC, "suspected_impostor");
            int i2 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                Long lValueOf2 = cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2));
                Long lValueOf3 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                int i3 = cursorC.getInt(iD4);
                String string = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                String string2 = cursorC.getString(iD6);
                String string3 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                String string4 = cursorC.getString(iD8);
                String string5 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                String string6 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                String string9 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                int i4 = i2;
                long j = cursorC.getLong(i4);
                int i5 = iD;
                int i6 = iD15;
                boolean z2 = cursorC.getInt(i6) != 0;
                iD15 = i6;
                int i7 = iD16;
                boolean z3 = cursorC.getInt(i7) != 0;
                iD16 = i7;
                int i8 = iD17;
                boolean z4 = cursorC.getInt(i8) != 0;
                iD17 = i8;
                int i9 = iD18;
                int i10 = cursorC.getInt(i9);
                iD18 = i9;
                int i11 = iD19;
                String string10 = cursorC.isNull(i11) ? null : cursorC.getString(i11);
                iD19 = i11;
                int i12 = iD20;
                String string11 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                iD20 = i12;
                int i13 = iD21;
                String string12 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                iD21 = i13;
                int i14 = iD22;
                String string13 = cursorC.isNull(i14) ? null : cursorC.getString(i14);
                iD22 = i14;
                int i15 = iD23;
                int i16 = cursorC.getInt(i15);
                iD23 = i15;
                int i17 = iD24;
                Long lValueOf4 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                iD24 = i17;
                int i18 = iD25;
                Long lValueOf5 = cursorC.isNull(i18) ? null : Long.valueOf(cursorC.getLong(i18));
                iD25 = i18;
                int i19 = iD26;
                String string14 = cursorC.isNull(i19) ? null : cursorC.getString(i19);
                iD26 = i19;
                int i20 = iD27;
                boolean z5 = cursorC.getInt(i20) != 0;
                iD27 = i20;
                int i21 = iD28;
                boolean z6 = cursorC.getInt(i21) != 0;
                iD28 = i21;
                int i22 = iD29;
                boolean z7 = cursorC.getInt(i22) != 0;
                iD29 = i22;
                int i23 = iD30;
                int i24 = cursorC.getInt(i23);
                iD30 = i23;
                int i25 = iD31;
                String string15 = cursorC.isNull(i25) ? null : cursorC.getString(i25);
                iD31 = i25;
                int i26 = iD32;
                String string16 = cursorC.isNull(i26) ? null : cursorC.getString(i26);
                iD32 = i26;
                int i27 = iD33;
                Integer numValueOf = cursorC.isNull(i27) ? null : Integer.valueOf(cursorC.getInt(i27));
                iD33 = i27;
                int i28 = iD34;
                Long lValueOf6 = cursorC.isNull(i28) ? null : Long.valueOf(cursorC.getLong(i28));
                iD34 = i28;
                int i29 = iD35;
                Long lValueOf7 = cursorC.isNull(i29) ? null : Long.valueOf(cursorC.getLong(i29));
                iD35 = i29;
                int i30 = iD36;
                Long lValueOf8 = cursorC.isNull(i30) ? null : Long.valueOf(cursorC.getLong(i30));
                iD36 = i30;
                int i31 = iD37;
                Long lValueOf9 = cursorC.isNull(i31) ? null : Long.valueOf(cursorC.getLong(i31));
                iD37 = i31;
                int i32 = iD38;
                String string17 = cursorC.isNull(i32) ? null : cursorC.getString(i32);
                iD38 = i32;
                int i33 = iD39;
                iD39 = i33;
                arrayList.add(new cs.p(lValueOf, lValueOf2, lValueOf3, i3, string, string2, string3, string4, string5, string6, string7, string8, string9, j, z2, z3, z4, i10, string10, string11, string12, string13, i16, lValueOf4, lValueOf5, string14, z5, z6, z7, i24, string15, string16, numValueOf, lValueOf6, lValueOf7, lValueOf8, lValueOf9, string17, cursorC.getInt(i33) != 0));
                iD = i5;
                i2 = i4;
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

    @Override // as.E0
    public void H(Collection<cs.p> collection, Collection<Long> collection2) {
        this.a.g();
        try {
            super.H(collection, collection2);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.E0
    public void I(cs.p... pVarArr) {
        this.a.f();
        this.a.g();
        try {
            this.b.l(pVarArr);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.E0
    public void J(long j) {
        this.a.f();
        z5.l lVarB = this.e.b();
        lVarB.i1(1, j);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.e.h(lVarB);
        }
    }

    @Override // as.E0
    public Object K(List<Long> list, boolean z2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new L(list, z2), continuation);
    }

    @Override // as.E0
    public Object L(long j, long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new w(j2, j), continuation);
    }

    @Override // as.E0
    public Object M(List<Long> list, long j, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new M(list, j), continuation);
    }

    @Override // as.E0
    public void N(long j, String str) {
        this.a.f();
        z5.l lVarB = this.g.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.g.h(lVarB);
        }
    }

    @Override // as.E0
    public Object O(long j, boolean z2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC1618o(z2, j), continuation);
    }

    public final /* synthetic */ Object O0(QA.f[] fVarArr, Continuation continuation) {
        return super.a(fVarArr, continuation);
    }

    @Override // as.E0
    public void P(long j, String str) {
        this.a.f();
        z5.l lVarB = this.j.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.j.h(lVarB);
        }
    }

    public final /* synthetic */ Object P0(QA.i[] iVarArr, Continuation continuation) {
        return super.b(iVarArr, continuation);
    }

    @Override // as.E0
    public Object Q(long j, boolean z2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC1619p(z2, j), continuation);
    }

    public final /* synthetic */ Object Q0(QA.g[] gVarArr, Continuation continuation) {
        return super.e(gVarArr, continuation);
    }

    @Override // as.E0
    public Object R(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new v(str, j), continuation);
    }

    public final /* synthetic */ Object R0(QA.h[] hVarArr, Continuation continuation) {
        return super.g(hVarArr, continuation);
    }

    @Override // as.E0
    public Object S(List<Long> list, long j, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new N(list, j), continuation);
    }

    public final /* synthetic */ Object S0(List list, Continuation continuation) {
        return super.l(list, continuation);
    }

    @Override // as.E0
    public Object T(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC1623t(str, j), continuation);
    }

    public final /* synthetic */ Object T0(QA.h[] hVarArr, Continuation continuation) {
        return super.b0(hVarArr, continuation);
    }

    @Override // as.E0
    public void U(long j, String str) {
        this.a.f();
        z5.l lVarB = this.l.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.l.h(lVarB);
        }
    }

    public final /* synthetic */ Object U0(QA.g[] gVarArr, Continuation continuation) {
        return super.a0(gVarArr, continuation);
    }

    @Override // as.E0
    public void V(long j, String str) {
        this.a.f();
        z5.l lVarB = this.m.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.m.h(lVarB);
        }
    }

    public final /* synthetic */ Object V0(QA.f[] fVarArr, Continuation continuation) {
        return super.Z(fVarArr, continuation);
    }

    @Override // as.E0
    public Object W(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new u(str, j), continuation);
    }

    public final /* synthetic */ Object W0(QA.i[] iVarArr, Continuation continuation) {
        return super.c0(iVarArr, continuation);
    }

    @Override // as.E0
    public Object X(long j, long j2, int i, int i2, boolean z2, String str, String str2, String str3, long j3, String str4, String str5, String str6, String str7, Long l, String str8, String str9, boolean z3, boolean z4, boolean z5, boolean z6, int i3, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC1622s(j2, i, i2, z2, str, str2, str3, j3, str4, str5, str6, str7, l, str8, str9, z3, z4, z5, z6, i3, j), continuation);
    }

    @Override // as.E0
    public Object Y(long j, long j2, int i, int i2, boolean z2, String str, String str2, boolean z3, String str3, long j3, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC1621r(j2, i, i2, z2, str, str2, z3, str3, j3, j), continuation);
    }

    @Override // as.E0
    public Object Z(final QA.f[] fVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.N0
            public final Object invoke(Object obj) {
                return this.C.V0(fVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public Object a(final QA.f[] fVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.L0
            public final Object invoke(Object obj) {
                return this.C.O0(fVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public Object a0(final QA.g[] gVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.J0
            public final Object invoke(Object obj) {
                return this.C.U0(gVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public Object b(final QA.i[] iVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.F0
            public final Object invoke(Object obj) {
                return this.C.P0(iVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public Object b0(final QA.h[] hVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.K0
            public final Object invoke(Object obj) {
                return this.C.T0(hVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public Object c0(final QA.i[] iVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.M0
            public final Object invoke(Object obj) {
                return this.C.W0(iVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public void d0(cs.p... pVarArr) {
        this.a.f();
        this.a.g();
        try {
            this.c.l(pVarArr);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.E0
    public Object e(final QA.g[] gVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.G0
            public final Object invoke(Object obj) {
                return this.C.Q0(gVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public Object g(final QA.h[] hVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.I0
            public final Object invoke(Object obj) {
                return this.C.R0(hVarArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public int i() {
        this.a.f();
        z5.l lVarB = this.d.b();
        try {
            this.a.g();
            try {
                int iX = lVarB.X();
                this.a.K();
                return iX;
            } finally {
                this.a.m();
            }
        } finally {
            this.d.h(lVarB);
        }
    }

    @Override // as.E0
    public Object i0(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new O(list), continuation);
    }

    @Override // as.E0
    public Object j(long[] jArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new K(jArr), continuation);
    }

    @Override // as.E0
    public Object j0(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new x(str, j), continuation);
    }

    @Override // as.E0
    public void k(List<Long> list) {
        this.a.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("DELETE FROM friends WHERE user_type IN (1, 2) AND id IN (");
        w5.e.a(sbB, list.size());
        sbB.append(")");
        z5.l lVarJ = this.a.j(sbB.toString());
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            lVarJ.i1(i, it.next().longValue());
            i++;
        }
        this.a.g();
        try {
            lVarJ.X();
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.E0
    public Object l(final List<Long> list, Continuation<? super List<Long>> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.H0
            public final Object invoke(Object obj) {
                return this.C.S0(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.E0
    public uy0.g<List<EncryptedTalkChannel>> n() {
        return androidx.room.a.a(this.a, false, new String[]{"friends"}, new y(s5.v.e("SELECT * FROM friends WHERE user_type IN (1, 2) AND hidden = 1", 0)));
    }

    @Override // as.E0
    public uy0.g<List<Long>> o() {
        return androidx.room.a.a(this.a, false, new String[]{"friends"}, new C(s5.v.e("SELECT id FROM friends", 0)));
    }

    @Override // as.E0
    public List<Long> p() {
        s5.v vVarE = s5.v.e("SELECT id FROM friends WHERE user_type IN (1, 2) AND type in (1, 2, 3)", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(Long.valueOf(cursorC.getLong(0)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.E0
    public uy0.g<List<Long>> q() {
        return androidx.room.a.a(this.a, false, new String[]{"friends"}, new A(s5.v.e("SELECT id FROM friends WHERE user_type IN (1, 2) AND type in (1, 2, 3)", 0)));
    }

    @Override // as.E0
    public uy0.g<List<EncryptedTalkChannel>> r() {
        return androidx.room.a.a(this.a, false, new String[]{"friends"}, new z(s5.v.e("SELECT * FROM friends WHERE user_type IN (1, 2) AND type in (1, 2, 3)", 0)));
    }

    @Override // as.E0
    public List<EncryptTypeWithId> s(long... jArr) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id, enc FROM friends WHERE id IN (");
        int length = jArr.length;
        w5.e.a(sbB, length);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), length);
        int i = 1;
        for (long j : jArr) {
            vVarE.i1(i, j);
            i++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new EncryptTypeWithId(cursorC.getLong(0), cursorC.isNull(1) ? null : Integer.valueOf(cursorC.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.E0
    public Object t(List<Long> list, Continuation<? super List<Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id FROM friends WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new I(vVarE), continuation);
    }

    @Override // as.E0
    public List<InvolvedChatIdsWithId> u(List<Long> list) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id, involved_chat_ids FROM friends WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new InvolvedChatIdsWithId(cursorC.getLong(0), cursorC.isNull(1) ? null : cursorC.getString(1)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.E0
    public Long v(long j) {
        s5.v vVarE = s5.v.e("SELECT id FROM friends WHERE account_id = ? order by id DESC limit 1", 1);
        vVarE.i1(1, j);
        this.a.f();
        Long lValueOf = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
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

    @Override // as.E0
    public cs.p w(long j) throws Throwable {
        s5.v vVar;
        cs.p pVar;
        s5.v vVarE = s5.v.e("SELECT * FROM friends WHERE id = ?", 1);
        vVarE.i1(1, j);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "contact_id");
            int iD3 = w5.a.d(cursorC, "id");
            int iD4 = w5.a.d(cursorC, "type");
            int iD5 = w5.a.d(cursorC, "uuid");
            int iD6 = w5.a.d(cursorC, "phone_number");
            int iD7 = w5.a.d(cursorC, "raw_phone_number");
            int iD8 = w5.a.d(cursorC, "name");
            int iD9 = w5.a.d(cursorC, "phonetic_name");
            int iD10 = w5.a.d(cursorC, "profile_image_url");
            int iD11 = w5.a.d(cursorC, "full_profile_image_url");
            int iD12 = w5.a.d(cursorC, "original_profile_image_url");
            int iD13 = w5.a.d(cursorC, "status_message");
            int iD14 = w5.a.d(cursorC, "chat_id");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "brand_new");
                int iD16 = w5.a.d(cursorC, "blocked");
                int iD17 = w5.a.d(cursorC, "favorite");
                int iD18 = w5.a.d(cursorC, "position");
                int iD19 = w5.a.d(cursorC, "v");
                int iD20 = w5.a.d(cursorC, "board_v");
                int iD21 = w5.a.d(cursorC, "ext");
                int iD22 = w5.a.d(cursorC, "nick_name");
                int iD23 = w5.a.d(cursorC, "user_type");
                int iD24 = w5.a.d(cursorC, "story_user_id");
                int iD25 = w5.a.d(cursorC, "account_id");
                int iD26 = w5.a.d(cursorC, "linked_services");
                int iD27 = w5.a.d(cursorC, "hidden");
                int iD28 = w5.a.d(cursorC, "purged");
                int iD29 = w5.a.d(cursorC, "suspended");
                int iD30 = w5.a.d(cursorC, "member_type");
                int iD31 = w5.a.d(cursorC, "involved_chat_ids");
                int iD32 = w5.a.d(cursorC, "contact_name");
                int iD33 = w5.a.d(cursorC, "enc");
                int iD34 = w5.a.d(cursorC, "created_at");
                int iD35 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD36 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD37 = w5.a.d(cursorC, "status_action_token");
                int iD38 = w5.a.d(cursorC, "access_permit");
                int iD39 = w5.a.d(cursorC, "suspected_impostor");
                if (cursorC.moveToFirst()) {
                    pVar = new cs.p(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2)), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.isNull(iD12) ? null : cursorC.getString(iD12), cursorC.isNull(iD13) ? null : cursorC.getString(iD13), cursorC.getLong(iD14), cursorC.getInt(iD15) != 0, cursorC.getInt(iD16) != 0, cursorC.getInt(iD17) != 0, cursorC.getInt(iD18), cursorC.isNull(iD19) ? null : cursorC.getString(iD19), cursorC.isNull(iD20) ? null : cursorC.getString(iD20), cursorC.isNull(iD21) ? null : cursorC.getString(iD21), cursorC.isNull(iD22) ? null : cursorC.getString(iD22), cursorC.getInt(iD23), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : Long.valueOf(cursorC.getLong(iD25)), cursorC.isNull(iD26) ? null : cursorC.getString(iD26), cursorC.getInt(iD27) != 0, cursorC.getInt(iD28) != 0, cursorC.getInt(iD29) != 0, cursorC.getInt(iD30), cursorC.isNull(iD31) ? null : cursorC.getString(iD31), cursorC.isNull(iD32) ? null : cursorC.getString(iD32), cursorC.isNull(iD33) ? null : Integer.valueOf(cursorC.getInt(iD33)), cursorC.isNull(iD34) ? null : Long.valueOf(cursorC.getLong(iD34)), cursorC.isNull(iD35) ? null : Long.valueOf(cursorC.getLong(iD35)), cursorC.isNull(iD36) ? null : Long.valueOf(cursorC.getLong(iD36)), cursorC.isNull(iD37) ? null : Long.valueOf(cursorC.getLong(iD37)), cursorC.isNull(iD38) ? null : cursorC.getString(iD38), cursorC.getInt(iD39) != 0);
                } else {
                    pVar = null;
                }
                cursorC.close();
                vVar.k();
                return pVar;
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

    @Override // as.E0
    public Long x(long j) {
        s5.v vVarE = s5.v.e("SELECT id FROM friends WHERE account_id = ?", 1);
        vVarE.i1(1, j);
        this.a.f();
        Long lValueOf = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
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

    @Override // as.E0
    public Object y(List<Long> list, Continuation<? super Map<Long, Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id, account_id FROM friends WHERE account_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new D(vVarE), continuation);
    }

    @Override // as.E0
    public Object z(List<Long> list, Continuation<? super List<Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT id FROM friends");
        sbB.append("\n");
        sbB.append("        WHERE id in (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND user_type IN (1, 2)");
        sbB.append("\n");
        sbB.append("        AND (involved_chat_ids IS NULL OR involved_chat_ids = '' OR involved_chat_ids = '[]')");
        sbB.append("\n");
        sbB.append("    ");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new E(vVarE), continuation);
    }
}
