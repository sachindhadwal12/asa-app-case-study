import { Navigate } from 'react-router-dom';

const ProtectedRoute = ({ component: Component }) => {
    return (
        !localStorage.getItem('loggedIn') ? <Component /> : <Navigate to="/register" />
    );
};

export default ProtectedRoute;
