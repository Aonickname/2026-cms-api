const deleteButton = document.getElementById('delete-btn');

if (deleteButton) {
    deleteButton.addEventListener('click', event => {
        let id = document.getElementById('content-id').value;

        fetch(`/api/contents/${id}`, {
            method: 'DELETE'
        })
            .then(response => {
                if (!response.ok) {
                    if (response.status === 401 || response.status === 403) {
                        alert('로그인이 필요하거나 삭제 권한이 없습니다.');
                        location.replace('/login');
                    } else {
                        alert('문제가 발생했습니다. 본인 글이 맞는지 확인해주세요.');
                    }
                    throw new Error('삭제 실패');
                }
                alert('삭제가 완료되었습니다.');
                location.replace('/contents');
            })
            .catch(error => console.log(error));
    });
}

// 수정 기능
const modifyButton = document.getElementById('modify-btn');

if (modifyButton) {
    modifyButton.addEventListener('click', event => {
        let params = new URLSearchParams(location.search);
        let id = params.get('id');

        fetch(`/api/contents/${id}`, {
            method: 'PUT',
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                description: document.getElementById('description').value
            })
        })
            .then(() => {
                alert('수정이 완료되었습니다.');
                location.replace(`/contents/${id}`);
            });
    });
}

// 생성 기능
const createButton = document.getElementById('create-btn');

if (createButton) {
    createButton.addEventListener("click", (event) => {
        fetch("/api/contents", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                title: document.getElementById("title").value,
                description: document.getElementById("description").value,
            }),
        }).then(() => {
            alert("등록이 완료되었습니다.");
            location.replace("/contents");
        });
    });
}

