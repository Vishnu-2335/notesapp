import './NoteCard.css';

function NoteCard({ note, deleteNote }) {
    return (
        <div className="note-card">
            
            <div className="card-content">
                <h2 className="note-title">{note.title}</h2>
                <p className="note-text">{note.content}</p>
            </div>

            <div className="card-buttons">
                <button
                    className="delete-btn"
                    onClick={() => deleteNote(note.id)}
                >
                    Delete
                </button>

                {/* <button
                    className="update-btn"
                    onClick={() => updateNote(note.id)}
                >
                    Update
                </button> */}
            </div>

        </div>
    );
}

export default NoteCard;