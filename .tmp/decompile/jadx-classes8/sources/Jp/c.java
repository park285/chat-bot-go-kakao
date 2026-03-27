package Jp;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.kakao.talk.application.App;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.util.PhoneNumberUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: ContactUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, d2 = {"LJp/c;", "", "<init>", "()V", "", "LJp/a;", "b", "()Ljava/util/List;", "a", "", "", "c", "()Ljava/util/Set;", "d", "", "", "[Ljava/lang/String;", "PHONE_PROJECTION", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String[] PHONE_PROJECTION = {"contact_id", "display_name", "data1", "phonetic_name"};
    public static final int c = 8;

    public final List<a> a() throws Exception {
        ArrayList arrayList = new ArrayList();
        Set<Long> setD = a.d();
        Cursor cursorQuery = App.I.a().getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, null, "display_name NOT LIKE '#%'", null, null);
        try {
            if (cursorQuery == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (cursorQuery.moveToFirst()) {
                do {
                    long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                    if (!setD.contains(Long.valueOf(j))) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("display_name"));
                        cursorQuery = App.I.a().getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, PHONE_PROJECTION, "contact_id = ?", new String[]{String.valueOf(j)}, null);
                        if (cursorQuery == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        try {
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data1"));
                                    if (string2 != null) {
                                        arrayList.add(new a(j, string, PhoneNumberUtils.a.j().l(string2, ""), string2, cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("phonetic_name"))));
                                    }
                                } while (cursorQuery.moveToNext());
                            }
                            Unit unit = Unit.a;
                            CloseableKt.a(cursorQuery, (Throwable) null);
                        } finally {
                        }
                    }
                } while (cursorQuery.moveToNext());
            }
            Unit unit2 = Unit.a;
            CloseableKt.a(cursorQuery, (Throwable) null);
            return arrayList;
        } finally {
        }
    }

    public final List<a> b() throws Exception {
        ArrayList arrayList = new ArrayList();
        Set<Long> setD = d();
        try {
            ContentResolver contentResolver = App.I.a().getContentResolver();
            Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
            String[] strArr = PHONE_PROJECTION;
            Cursor cursorQuery = contentResolver.query(uri, strArr, "data1 IS NOT NULL AND display_name NOT LIKE '#%'", null, null);
            try {
                if (cursorQuery == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex(strArr[0]);
                    int columnIndex2 = cursorQuery.getColumnIndex(strArr[1]);
                    int columnIndex3 = cursorQuery.getColumnIndex(strArr[2]);
                    do {
                        long j = cursorQuery.getLong(columnIndex);
                        if (!setD.contains(Long.valueOf(j))) {
                            String string = cursorQuery.getString(columnIndex2);
                            String string2 = cursorQuery.getString(columnIndex3);
                            Regex regexJ = PhoneNumberUtils.a.j();
                            Intrinsics.g(string2);
                            arrayList.add(new a(j, string, regexJ.l(string2, ""), string2, cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(PHONE_PROJECTION[3]))));
                        }
                    } while (cursorQuery.moveToNext());
                }
                Unit unit = Unit.a;
                CloseableKt.a(cursorQuery, (Throwable) null);
                return arrayList;
            } finally {
            }
        } catch (SQLiteException e) {
            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException(e), null, 2, null);
            return a();
        } catch (SecurityException unused) {
            return arrayList;
        }
    }

    public final Set<Long> c() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            Cursor cursorQuery = App.I.a().getContentResolver().query(ContactsContract.Groups.CONTENT_URI, new String[]{"_id", "title", "group_visible"}, "title LIKE '#%' AND deleted = 0 AND group_visible = 1", null, null);
            try {
                if (cursorQuery == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Cursor cursor = cursorQuery.getCount() > 0 ? cursorQuery : null;
                if (cursor != null) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    int columnIndex2 = cursor.getColumnIndex("title");
                    if (cursor.moveToFirst()) {
                        do {
                            long j = cursor.getLong(columnIndex);
                            cursor.getString(columnIndex2);
                            linkedHashSet.add(Long.valueOf(j));
                        } while (cursor.moveToNext());
                    }
                    Unit unit = Unit.a;
                }
                CloseableKt.a(cursorQuery, (Throwable) null);
                return linkedHashSet;
            } finally {
            }
        } catch (Exception e) {
            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException(e), null, 2, null);
            return linkedHashSet;
        }
    }

    public final Set<Long> d() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            Set<Long> setC = a.c();
            if (setC.isEmpty()) {
                setC = null;
            }
            if (setC != null) {
                Cursor cursorQuery = App.I.a().getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id"}, "data1 IN (" + TextUtils.join(", ", setC) + ") AND mimetype = 'vnd.android.cursor.item/group_membership'", null, null);
                try {
                    if (cursorQuery == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    Cursor cursor = cursorQuery.getCount() > 0 ? cursorQuery : null;
                    if (cursor != null) {
                        if (cursor.moveToFirst()) {
                            do {
                                linkedHashSet.add(Long.valueOf(cursor.getLong(0)));
                            } while (cursor.moveToNext());
                        }
                        Unit unit = Unit.a;
                    }
                    CloseableKt.a(cursorQuery, (Throwable) null);
                    return linkedHashSet;
                } finally {
                }
            }
        } catch (Exception e) {
            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException(e), null, 2, null);
        }
        return linkedHashSet;
    }
}
