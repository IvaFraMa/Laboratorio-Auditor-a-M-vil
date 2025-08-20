package z1;

import android.database.sqlite.SQLiteDatabase;
/* loaded from: classes.dex */
public final /* synthetic */ class d1 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f.e f4460d;

    public /* synthetic */ d1(f.e eVar, int i5) {
        this.c = i5;
        this.f4460d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        f.e eVar = this.f4460d;
        switch (i5) {
            case 0:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE targets (target_id INTEGER PRIMARY KEY, canonical_id TEXT, snapshot_version_seconds INTEGER, snapshot_version_nanos INTEGER, resume_token BLOB, last_listen_sequence_number INTEGER,target_proto BLOB)");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE INDEX query_targets ON targets (canonical_id, target_id)");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE target_globals (highest_target_id INTEGER, highest_listen_sequence_number INTEGER, last_remote_snapshot_version_seconds INTEGER, last_remote_snapshot_version_nanos INTEGER)");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE target_documents (target_id INTEGER, path TEXT, PRIMARY KEY (target_id, path))");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE INDEX document_targets ON target_documents (path, target_id)");
                return;
            case 1:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE data_migrations (migration_name TEXT, PRIMARY KEY (migration_name))");
                return;
            case 2:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE document_overlays (uid TEXT, collection_path TEXT, document_id TEXT, collection_group TEXT, largest_batch_id INTEGER, overlay_mutation BLOB, PRIMARY KEY (uid, collection_path, document_id))");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE INDEX batch_id_overlay ON document_overlays (uid, largest_batch_id)");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE INDEX collection_group_overlay ON document_overlays (uid, collection_group)");
                return;
            case 3:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE index_configuration (index_id INTEGER, collection_group TEXT, index_proto BLOB, PRIMARY KEY (index_id))");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE index_state (index_id INTEGER, uid TEXT, sequence_number INTEGER, read_time_seconds INTEGER, read_time_nanos INTEGER, document_key TEXT, largest_batch_id INTEGER, PRIMARY KEY (index_id, uid))");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE index_entries (index_id INTEGER, uid TEXT, array_value BLOB, directional_value BLOB, document_key TEXT, PRIMARY KEY (index_id, uid, array_value, directional_value, document_key))");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE INDEX read_time ON remote_documents(read_time_seconds, read_time_nanos)");
                return;
            case 4:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE remote_documents (path TEXT PRIMARY KEY, contents BLOB)");
                return;
            case 5:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE globals (name TEXT PRIMARY KEY, value BLOB)");
                return;
            case 6:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE bundles (bundle_id TEXT PRIMARY KEY, create_time_seconds INTEGER, create_time_nanos INTEGER, schema_version INTEGER, total_documents INTEGER, total_bytes INTEGER)");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE named_queries (name TEXT PRIMARY KEY, read_time_seconds INTEGER, read_time_nanos INTEGER, bundled_query_proto BLOB)");
                return;
            case 7:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE mutation_queues (uid TEXT PRIMARY KEY, last_acknowledged_batch_id INTEGER, last_stream_token BLOB)");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE mutations (uid TEXT, batch_id INTEGER, mutations BLOB, PRIMARY KEY (uid, batch_id))");
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE document_mutations (uid TEXT, path TEXT, batch_id INTEGER, PRIMARY KEY (uid, path, batch_id))");
                return;
            default:
                ((SQLiteDatabase) eVar.f1222b).execSQL("CREATE TABLE collection_parents (collection_id TEXT, parent TEXT, PRIMARY KEY(collection_id, parent))");
                return;
        }
    }
}
