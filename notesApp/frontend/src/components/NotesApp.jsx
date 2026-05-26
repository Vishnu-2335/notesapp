import React, { useEffect, useState } from 'react'
import NoteCard from './NoteCard';
import axios from 'axios';
function NotesApp() {

    const [notes, setNotes] = useState([]);

    const [title, setTitle] = useState("");

    const [content, setContent] = useState('');

    const BASE_URL = 'http://localhost:8080/notes';
    useEffect(() => {
        fetchNotes();
    }, []);

    const fetchNotes = async () => {
        const res = await axios.get(`${BASE_URL}`);
        setNotes(res.data);
    };

    const addNote = async () => {
        if (title === '' || content === '') {
            alert('Please fill all fields');
            return;
        }

        const note = {
            title,
            content
        };

        await axios.post(`${BASE_URL}`, note);

        setTitle('');
        setContent('');

        fetchNotes();
    };

    const deleteNote = async (id) => {
        await axios.delete(`${BASE_URL}/${id}`);

        fetchNotes();
    };
    return (
        <div className='notes-container'>
            <div className='card p-4 shadow'>
                <h1 className='text-center mb-4'>Notes App</h1>

                <input
                    onChange={(e) => setTitle(e.target.value)}
                />

                <textarea
                    className='form-control mb-3'
                    placeholder='Enter content'
                    rows='4'
                    value={content}
                    onChange={(e) => setContent(e.target.value)}
                />

                <button
                    className='btn btn-primary'
                    onClick={addNote}>
                    Add Note
                </button>
            </div>

            <div className="notes-container">
                {
                    notes.map((note) => (
                        <NoteCard
                            key={note.id}
                            note={note}
                            deleteNote={deleteNote}
                        />
                    ))
                }
            </div>
        </div>
    )
}

export default NotesApp