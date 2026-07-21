import {
    createContext,
    useContext,
    useState
} from "react";

import { loginUser as loginApi } from "../api/api";

// eslint-disable-next-line react-refresh/only-export-components
export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {

    const [user, setUser] = useState(
        JSON.parse(localStorage.getItem("user"))
    );

    const login = async (email, password) => {

        const response = await loginApi({
            email,
            password
        });

        /*
            Backend Response

            {
                success,
                message,
                data:{
                    accessToken,
                    tokenType,
                    expiresIn,
                    user
                }
            }
        */

        const result = response.data;

        if (!result.success) {
            throw new Error(result.message);
        }

        const loginData = result.data;

        localStorage.setItem(
            "token",
            loginData.accessToken
        );

        localStorage.setItem(
            "user",
            JSON.stringify(loginData.user)
        );

        setUser(loginData.user);

        return loginData;
    };

    const logout = () => {

        localStorage.removeItem("token");
        localStorage.removeItem("user");

        setUser(null);

    };

    return (

        <AuthContext.Provider
            value={{
                user,
                login,
                logout
            }}
        >
            {children}
        </AuthContext.Provider>

    );

};

// eslint-disable-next-line react-refresh/only-export-components
export const useAuth = () => useContext(AuthContext);