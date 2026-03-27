package z5;

import android.database.Cursor;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ds.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lz5/g;", "", "tableName", "", "Lds/a;", "a", "(Lz5/g;Ljava/lang/String;)Ljava/util/Map;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g {
    public static final Map<String, Column> a(z5.g gVar, String str) {
        Intrinsics.j(gVar, "<this>");
        Intrinsics.j(str, "tableName");
        HashMap map = new HashMap();
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(" + str + ")");
        try {
            if (cursorX3.getColumnCount() > 0) {
                int columnIndex = cursorX3.getColumnIndex("name");
                int columnIndex2 = cursorX3.getColumnIndex("type");
                int columnIndex3 = cursorX3.getColumnIndex("notnull");
                int columnIndex4 = cursorX3.getColumnIndex("pk");
                while (cursorX3.moveToNext()) {
                    String string = cursorX3.getString(columnIndex);
                    Intrinsics.g(string);
                    map.put(string, new Column(string, cursorX3.getString(columnIndex2), cursorX3.getInt(columnIndex3) != 0, cursorX3.getInt(columnIndex4)));
                }
            }
            Unit unit = Unit.a;
            CloseableKt.a(cursorX3, (Throwable) null);
            return map;
        } finally {
        }
    }
}
