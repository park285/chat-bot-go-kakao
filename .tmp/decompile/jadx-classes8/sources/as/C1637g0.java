package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.C1913A;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1637g0 implements InterfaceC1635f0 {
    public final s5.s a;
    public final s5.j<C1913A> b;
    public final Zr.b c = new Zr.b();
    public final s5.i<C1913A> d;
    public final s5.B e;
    public final s5.B f;

    /* JADX INFO: renamed from: as.g0$a */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class a implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1637g0.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$b */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class b implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1637g0.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$c */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class c extends s5.j<C1913A> {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `music_playlist` (`_id`,`song_id`,`song_name`,`song_url`,`duration`,`album_id`,`album_name`,`album_url`,`album_thumbnail_url`,`artist_id`,`artist_name`,`adult`,`song_cache`,`song_file_length`,`song_order`,`create_at`,`play_count`,`menu_id`,`v`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1913A c1913a) {
            if (c1913a.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, c1913a.getId().longValue());
            }
            lVar.S0(2, c1913a.getSongId());
            if (c1913a.getSongName() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, c1913a.getSongName());
            }
            if (c1913a.getSongUrl() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, c1913a.getSongUrl());
            }
            if (c1913a.getDuration() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, c1913a.getDuration().longValue());
            }
            if (c1913a.getAlbumId() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c1913a.getAlbumId());
            }
            if (c1913a.getAlbumName() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, c1913a.getAlbumName());
            }
            if (c1913a.getAlbumUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, c1913a.getAlbumUrl());
            }
            if (c1913a.getAlbumThumbnailUrl() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, c1913a.getAlbumThumbnailUrl());
            }
            if (c1913a.getArtistId() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, c1913a.getArtistId());
            }
            if (c1913a.getArtistName() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, c1913a.getArtistName());
            }
            if ((c1913a.getAdult() == null ? null : Integer.valueOf(c1913a.getAdult().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, r0.intValue());
            }
            if (c1913a.getSongCache() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, c1913a.getSongCache());
            }
            if (c1913a.getSongFileLength() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, c1913a.getSongFileLength().longValue());
            }
            lVar.i1(15, c1913a.getSongOrder());
            lVar.i1(16, C1637g0.this.c.b(c1913a.getCreateAt()));
            if (c1913a.getPlayCount() == null) {
                lVar.N1(17);
            } else {
                lVar.i1(17, c1913a.getPlayCount().intValue());
            }
            if (c1913a.getMenuId() == null) {
                lVar.N1(18);
            } else {
                lVar.S0(18, c1913a.getMenuId());
            }
            if (c1913a.getV() == null) {
                lVar.N1(19);
            } else {
                lVar.S0(19, c1913a.getV());
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$d */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class d extends s5.i<C1913A> {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `music_playlist` SET `_id` = ?,`song_id` = ?,`song_name` = ?,`song_url` = ?,`duration` = ?,`album_id` = ?,`album_name` = ?,`album_url` = ?,`album_thumbnail_url` = ?,`artist_id` = ?,`artist_name` = ?,`adult` = ?,`song_cache` = ?,`song_file_length` = ?,`song_order` = ?,`create_at` = ?,`play_count` = ?,`menu_id` = ?,`v` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1913A c1913a) {
            if (c1913a.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, c1913a.getId().longValue());
            }
            lVar.S0(2, c1913a.getSongId());
            if (c1913a.getSongName() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, c1913a.getSongName());
            }
            if (c1913a.getSongUrl() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, c1913a.getSongUrl());
            }
            if (c1913a.getDuration() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, c1913a.getDuration().longValue());
            }
            if (c1913a.getAlbumId() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c1913a.getAlbumId());
            }
            if (c1913a.getAlbumName() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, c1913a.getAlbumName());
            }
            if (c1913a.getAlbumUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, c1913a.getAlbumUrl());
            }
            if (c1913a.getAlbumThumbnailUrl() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, c1913a.getAlbumThumbnailUrl());
            }
            if (c1913a.getArtistId() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, c1913a.getArtistId());
            }
            if (c1913a.getArtistName() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, c1913a.getArtistName());
            }
            if ((c1913a.getAdult() == null ? null : Integer.valueOf(c1913a.getAdult().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, r0.intValue());
            }
            if (c1913a.getSongCache() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, c1913a.getSongCache());
            }
            if (c1913a.getSongFileLength() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, c1913a.getSongFileLength().longValue());
            }
            lVar.i1(15, c1913a.getSongOrder());
            lVar.i1(16, C1637g0.this.c.b(c1913a.getCreateAt()));
            if (c1913a.getPlayCount() == null) {
                lVar.N1(17);
            } else {
                lVar.i1(17, c1913a.getPlayCount().intValue());
            }
            if (c1913a.getMenuId() == null) {
                lVar.N1(18);
            } else {
                lVar.S0(18, c1913a.getMenuId());
            }
            if (c1913a.getV() == null) {
                lVar.N1(19);
            } else {
                lVar.S0(19, c1913a.getV());
            }
            if (c1913a.getId() == null) {
                lVar.N1(20);
            } else {
                lVar.i1(20, c1913a.getId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$e */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM music_playlist";
        }
    }

    /* JADX INFO: renamed from: as.g0$f */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class f extends s5.B {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM music_playlist where _id = ?";
        }
    }

    /* JADX INFO: renamed from: as.g0$g */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class g implements Callable<Long> {
        public final /* synthetic */ C1913A C;

        public g(C1913A c1913a) {
            this.C = c1913a;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            C1637g0.this.a.g();
            try {
                Long lValueOf = Long.valueOf(C1637g0.this.b.m(this.C));
                C1637g0.this.a.K();
                return lValueOf;
            } finally {
                C1637g0.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$h */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class h implements Callable<Unit> {
        public final /* synthetic */ C1913A C;

        public h(C1913A c1913a) {
            this.C = c1913a;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1637g0.this.a.g();
            try {
                C1637g0.this.d.j(this.C);
                C1637g0.this.a.K();
                return Unit.a;
            } finally {
                C1637g0.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$i */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class i implements Callable<Unit> {
        public i() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1637g0.this.e.b();
            try {
                C1637g0.this.a.g();
                try {
                    lVarB.X();
                    C1637g0.this.a.K();
                    return Unit.a;
                } finally {
                    C1637g0.this.a.m();
                }
            } finally {
                C1637g0.this.e.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$j */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class j implements Callable<Unit> {
        public final /* synthetic */ long C;

        public j(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1637g0.this.f.b();
            lVarB.i1(1, this.C);
            try {
                C1637g0.this.a.g();
                try {
                    lVarB.X();
                    C1637g0.this.a.K();
                    return Unit.a;
                } finally {
                    C1637g0.this.a.m();
                }
            } finally {
                C1637g0.this.f.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.g0$k */
    /* JADX INFO: compiled from: MusicPlayListDao_Impl.java */
    public class k implements Callable<List<C1913A>> {
        public final /* synthetic */ s5.v C;

        public k(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1913A> call() throws Exception {
            k kVar;
            Boolean boolValueOf;
            int i;
            int i2;
            Long lValueOf;
            Cursor cursorC = w5.b.c(C1637g0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "song_id");
                int iD3 = w5.a.d(cursorC, "song_name");
                int iD4 = w5.a.d(cursorC, "song_url");
                int iD5 = w5.a.d(cursorC, "duration");
                int iD6 = w5.a.d(cursorC, "album_id");
                int iD7 = w5.a.d(cursorC, "album_name");
                int iD8 = w5.a.d(cursorC, "album_url");
                int iD9 = w5.a.d(cursorC, "album_thumbnail_url");
                int iD10 = w5.a.d(cursorC, "artist_id");
                int iD11 = w5.a.d(cursorC, "artist_name");
                int iD12 = w5.a.d(cursorC, "adult");
                int iD13 = w5.a.d(cursorC, "song_cache");
                int iD14 = w5.a.d(cursorC, "song_file_length");
                try {
                    int iD15 = w5.a.d(cursorC, "song_order");
                    int iD16 = w5.a.d(cursorC, "create_at");
                    int iD17 = w5.a.d(cursorC, "play_count");
                    int iD18 = w5.a.d(cursorC, "menu_id");
                    int iD19 = w5.a.d(cursorC, "v");
                    int i3 = iD14;
                    ArrayList arrayList = new ArrayList(cursorC.getCount());
                    while (cursorC.moveToNext()) {
                        Long lValueOf2 = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                        String string = cursorC.getString(iD2);
                        String string2 = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                        String string3 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                        Long lValueOf3 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                        String string4 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                        String string5 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                        String string6 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                        String string7 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                        String string8 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                        String string9 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                        Integer numValueOf = cursorC.isNull(iD12) ? null : Integer.valueOf(cursorC.getInt(iD12));
                        if (numValueOf == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        String string10 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                        int i4 = i3;
                        if (cursorC.isNull(i4)) {
                            int i5 = iD15;
                            i = iD;
                            i2 = i5;
                            lValueOf = null;
                        } else {
                            int i6 = iD15;
                            i = iD;
                            i2 = i6;
                            lValueOf = Long.valueOf(cursorC.getLong(i4));
                        }
                        int i7 = cursorC.getInt(i2);
                        int i8 = i2;
                        int i9 = iD16;
                        int i10 = iD13;
                        int i11 = iD2;
                        kVar = this;
                        try {
                            Date dateA = C1637g0.this.c.a(cursorC.getLong(i9));
                            int i12 = iD17;
                            int i13 = iD18;
                            int i14 = iD19;
                            iD17 = i12;
                            arrayList.add(new C1913A(lValueOf2, string, string2, string3, lValueOf3, string4, string5, string6, string7, string8, string9, boolValueOf, string10, lValueOf, i7, dateA, cursorC.isNull(i12) ? null : Integer.valueOf(cursorC.getInt(i12)), cursorC.isNull(i13) ? null : cursorC.getString(i13), cursorC.isNull(i14) ? null : cursorC.getString(i14)));
                            iD18 = i13;
                            iD19 = i14;
                            iD = i;
                            iD13 = i10;
                            iD15 = i8;
                            i3 = i4;
                            iD2 = i11;
                            iD16 = i9;
                        } catch (Throwable th) {
                            th = th;
                            cursorC.close();
                            kVar.C.k();
                            throw th;
                        }
                    }
                    cursorC.close();
                    this.C.k();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    kVar = this;
                }
            } catch (Throwable th3) {
                th = th3;
                kVar = this;
            }
        }
    }

    public C1637g0(s5.s sVar) {
        this.a = sVar;
        this.b = new c(sVar);
        this.d = new d(sVar);
        this.e = new e(sVar);
        this.f = new f(sVar);
    }

    public static List<Class<?>> n() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1635f0
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new i(), continuation);
    }

    @Override // as.InterfaceC1635f0
    public Object b(String str, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT MAX(song_file_length) FROM music_playlist WHERE song_id = ?", 1);
        vVarE.S0(1, str);
        return androidx.room.a.b(this.a, false, w5.b.a(), new a(vVarE), continuation);
    }

    @Override // as.InterfaceC1635f0
    public Object c(Continuation<? super List<C1913A>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM music_playlist", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new k(vVarE), continuation);
    }

    @Override // as.InterfaceC1635f0
    public Object d(C1913A c1913a, Continuation<? super Long> continuation) {
        return androidx.room.a.c(this.a, true, new g(c1913a), continuation);
    }

    @Override // as.InterfaceC1635f0
    public Object e(C1913A c1913a, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new h(c1913a), continuation);
    }

    @Override // as.InterfaceC1635f0
    public Object f(Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT MIN(_id) FROM music_playlist", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new b(vVarE), continuation);
    }

    @Override // as.InterfaceC1635f0
    public Object g(long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new j(j2), continuation);
    }
}
