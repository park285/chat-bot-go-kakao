package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1633e0 implements InterfaceC1631d0 {
    public final s5.s a;
    public final s5.j<cs.w> b;
    public final Zr.b c = new Zr.b();
    public final s5.B d;

    /* JADX INFO: renamed from: as.e0$a */
    /* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
    public class a extends s5.j<cs.w> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `music_history` (`song_id`,`song_name`,`song_url`,`duration`,`album_id`,`album_name`,`album_url`,`album_thumbnail_url`,`artist_id`,`artist_name`,`adult`,`song_cache`,`song_file_length`,`song_order`,`create_at`,`play_count`,`menu_id`,`v`,`_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.w wVar) {
            lVar.S0(1, wVar.getSongId());
            if (wVar.getSongName() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, wVar.getSongName());
            }
            if (wVar.getSongUrl() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, wVar.getSongUrl());
            }
            if (wVar.getDuration() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, wVar.getDuration().longValue());
            }
            if (wVar.getAlbumId() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, wVar.getAlbumId());
            }
            if (wVar.getAlbumName() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, wVar.getAlbumName());
            }
            if (wVar.getAlbumUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, wVar.getAlbumUrl());
            }
            if (wVar.getAlbumThumbnailUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, wVar.getAlbumThumbnailUrl());
            }
            if (wVar.getArtistId() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, wVar.getArtistId());
            }
            if (wVar.getArtistName() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, wVar.getArtistName());
            }
            if ((wVar.getAdult() == null ? null : Integer.valueOf(wVar.getAdult().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, r0.intValue());
            }
            if (wVar.getSongCache() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, wVar.getSongCache());
            }
            if (wVar.getSongFileLength() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, wVar.getSongFileLength().longValue());
            }
            lVar.i1(14, wVar.getSongOrder());
            lVar.i1(15, C1633e0.this.c.b(wVar.getCreateAt()));
            if (wVar.getPlayCount() == null) {
                lVar.N1(16);
            } else {
                lVar.i1(16, wVar.getPlayCount().intValue());
            }
            if (wVar.getMenuId() == null) {
                lVar.N1(17);
            } else {
                lVar.S0(17, wVar.getMenuId());
            }
            if (wVar.getV() == null) {
                lVar.N1(18);
            } else {
                lVar.S0(18, wVar.getV());
            }
            if (wVar.getId() == null) {
                lVar.N1(19);
            } else {
                lVar.i1(19, wVar.getId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.e0$b */
    /* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM music_history WHERE song_id IN (SELECT song_id from music_history ORDER BY create_at ASC LIMIT ?)";
        }
    }

    /* JADX INFO: renamed from: as.e0$c */
    /* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ cs.w C;

        public c(cs.w wVar) {
            this.C = wVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1633e0.this.a.g();
            try {
                C1633e0.this.b.k(this.C);
                C1633e0.this.a.K();
                return Unit.a;
            } finally {
                C1633e0.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.e0$d */
    /* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
    public class d implements Callable<Unit> {
        public final /* synthetic */ long C;

        public d(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1633e0.this.d.b();
            lVarB.i1(1, this.C);
            try {
                C1633e0.this.a.g();
                try {
                    lVarB.X();
                    C1633e0.this.a.K();
                    return Unit.a;
                } finally {
                    C1633e0.this.a.m();
                }
            } finally {
                C1633e0.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.e0$e */
    /* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
    public class e implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Cursor cursorC = w5.b.c(C1633e0.this.a, this.C, false, (CancellationSignal) null);
            try {
                long jValueOf = cursorC.moveToFirst() ? Long.valueOf(cursorC.getLong(0)) : 0L;
                cursorC.close();
                this.C.k();
                return jValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.e0$f */
    /* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
    public class f implements Callable<List<cs.w>> {
        public final /* synthetic */ s5.v C;

        public f(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.w> call() throws Exception {
            f fVar;
            Boolean boolValueOf;
            Cursor cursorC = w5.b.c(C1633e0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "song_id");
                int iD2 = w5.a.d(cursorC, "song_name");
                int iD3 = w5.a.d(cursorC, "song_url");
                int iD4 = w5.a.d(cursorC, "duration");
                int iD5 = w5.a.d(cursorC, "album_id");
                int iD6 = w5.a.d(cursorC, "album_name");
                int iD7 = w5.a.d(cursorC, "album_url");
                int iD8 = w5.a.d(cursorC, "album_thumbnail_url");
                int iD9 = w5.a.d(cursorC, "artist_id");
                int iD10 = w5.a.d(cursorC, "artist_name");
                int iD11 = w5.a.d(cursorC, "adult");
                int iD12 = w5.a.d(cursorC, "song_cache");
                int iD13 = w5.a.d(cursorC, "song_file_length");
                int iD14 = w5.a.d(cursorC, "song_order");
                try {
                    int iD15 = w5.a.d(cursorC, "create_at");
                    int iD16 = w5.a.d(cursorC, "play_count");
                    int iD17 = w5.a.d(cursorC, "menu_id");
                    int iD18 = w5.a.d(cursorC, "v");
                    int iD19 = w5.a.d(cursorC, "_id");
                    int i = iD14;
                    ArrayList arrayList = new ArrayList(cursorC.getCount());
                    while (cursorC.moveToNext()) {
                        String string = cursorC.getString(iD);
                        String string2 = cursorC.isNull(iD2) ? null : cursorC.getString(iD2);
                        String string3 = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                        Long lValueOf = cursorC.isNull(iD4) ? null : Long.valueOf(cursorC.getLong(iD4));
                        String string4 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                        String string5 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                        String string6 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                        String string7 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                        String string8 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                        String string9 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                        Integer numValueOf = cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11));
                        if (numValueOf == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        String string10 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                        Long lValueOf2 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                        int i2 = i;
                        int i3 = cursorC.getInt(i2);
                        int i4 = iD;
                        int i5 = iD15;
                        int i6 = iD13;
                        int i7 = iD2;
                        fVar = this;
                        try {
                            Date dateA = C1633e0.this.c.a(cursorC.getLong(i5));
                            int i8 = iD16;
                            Integer numValueOf2 = cursorC.isNull(i8) ? null : Integer.valueOf(cursorC.getInt(i8));
                            int i9 = iD17;
                            int i10 = iD18;
                            iD16 = i8;
                            int i11 = iD19;
                            iD19 = i11;
                            arrayList.add(new cs.w(string, string2, string3, lValueOf, string4, string5, string6, string7, string8, string9, boolValueOf, string10, lValueOf2, i3, dateA, numValueOf2, cursorC.isNull(i9) ? null : cursorC.getString(i9), cursorC.isNull(i10) ? null : cursorC.getString(i10), cursorC.isNull(i11) ? null : Long.valueOf(cursorC.getLong(i11))));
                            iD17 = i9;
                            iD18 = i10;
                            iD13 = i6;
                            iD = i4;
                            i = i2;
                            iD2 = i7;
                            iD15 = i5;
                        } catch (Throwable th) {
                            th = th;
                            cursorC.close();
                            fVar.C.k();
                            throw th;
                        }
                    }
                    cursorC.close();
                    this.C.k();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    fVar = this;
                }
            } catch (Throwable th3) {
                th = th3;
                fVar = this;
            }
        }
    }

    /* JADX INFO: renamed from: as.e0$g */
    /* JADX INFO: compiled from: MusicHistoryDao_Impl.java */
    public class g implements Callable<Unit> {
        public final /* synthetic */ List C;

        public g(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM music_history WHERE song_id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = C1633e0.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.S0(i, (String) it.next());
                i++;
            }
            C1633e0.this.a.g();
            try {
                lVarJ.X();
                C1633e0.this.a.K();
                return Unit.a;
            } finally {
                C1633e0.this.a.m();
            }
        }
    }

    public C1633e0(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.d = new b(sVar);
    }

    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1631d0
    public Object a(Continuation<? super List<cs.w>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM music_history ORDER BY create_at DESC", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new f(vVarE), continuation);
    }

    @Override // as.InterfaceC1631d0
    public Object b(Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT COUNT(*) FROM music_history", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.InterfaceC1631d0
    public Object c(List<String> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new g(list), continuation);
    }

    @Override // as.InterfaceC1631d0
    public Object d(long j, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(j), continuation);
    }

    @Override // as.InterfaceC1631d0
    public Object e(cs.w wVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(wVar), continuation);
    }
}
